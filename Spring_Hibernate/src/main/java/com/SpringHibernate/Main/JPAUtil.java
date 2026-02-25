package com.SpringHibernate.Main;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.stereotype.Component;

@Component
public class JPAUtil {
	
//	@PostConstruct   //If you want to to run this method at the time of Bean Creation we will use @PostConstruct annotation
//	public void display() {
//		System.out.println("Display");
//	}
//	
//	@PostConstruct   //This will run when we create ioc in the main.
//	public void print() {
//		System.out.println("Print");
//	}
//	
//	//Both Display and print will run when we create the ioc in main and run the program
//	
//	@PreDestroy
//	public void destroy() {
//		System.out.println("Destroy after connection is close");
//	}
	
	private EntityManagerFactory emf ;
	private EntityManager em;
	
	public EntityManagerFactory getEmf() {
		return emf;
	}



	//Removing setters to get 100% test coverage because there is no need of setters.
//	public void setEmf(EntityManagerFactory emf) {
//		this.emf = emf;
//	}



	public EntityManager getEm() {
		return em;
	}



//	public void setEm(EntityManager em) {
//		this.em = em;
//	}



	@PostConstruct
	public void createConnection() {
		emf = Persistence.createEntityManagerFactory("postgres");
		em = emf.createEntityManager();
		
		System.out.println("Connection");
	}
	
	
	
	@PreDestroy
	public void destroyConnection() {
		em.close();
		emf.close();
		System.out.println("Closed");
	}
	

}
