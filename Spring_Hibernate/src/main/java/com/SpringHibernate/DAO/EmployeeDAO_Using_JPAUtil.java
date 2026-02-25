package com.SpringHibernate.DAO;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.SpringHibernate.DTO.Employee;
import com.SpringHibernate.Main.JPAUtil;

@Repository
public class EmployeeDAO_Using_JPAUtil {
	
	@Autowired
	JPAUtil jpa;
	
	EntityManager em ;
	@PostConstruct
	public void EntityManagerInitializer()
	{
		em = jpa.getEm();
	}
	
	public void insert(Employee e) {
		em.getTransaction().begin();
		Employee emp = findById(e.getId());
		if(emp==null) {
			em.persist(e);
		}
		else {
			System.out.println("Data Exist");
		}
		
		em.getTransaction().commit();
	}

	public Employee findById(int id) {
        return em.find(Employee.class, id);
    }
}

