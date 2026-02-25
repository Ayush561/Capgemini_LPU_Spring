package com.SpringHibernate.DAO;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.SpringHibernate.DTO.Employee;

@Repository
public class EmployeeDAO {

    //@Autowired //If we are using @PostConstruct in the Configuration class instead of bean then we must remove Autowired Annotation.
    private EntityManager entityManager;

    public void insert(Employee e) {
        entityManager.getTransaction().begin();

        Employee emp = findById(e.getId());
        if (emp == null) {
            entityManager.persist(e);
            System.out.println("Employee Inserted");
        } else {
            System.out.println("Data Exist");
        }

        entityManager.getTransaction().commit();
    }

    
    public Employee findById(int id) {
        return entityManager.find(Employee.class, id);
    }

    
    public void update(Employee e) {
        entityManager.getTransaction().begin();

        Employee emp = findById(e.getId());
        if (emp != null) {
            emp.setName(e.getName());
            emp.setSalary(e.getSalary());
            entityManager.merge(emp);
            System.out.println("Employee Updated");
        } else {
            System.out.println("Employee Not Found");
        }

        entityManager.getTransaction().commit();
    }
    
    public void delete(int id) {
        entityManager.getTransaction().begin();

        Employee emp = findById(id);
        if (emp != null) {
            entityManager.remove(emp);
            System.out.println("Employee Deleted");
        } else {
            System.out.println("Employee Not Found");
        }

        entityManager.getTransaction().commit();
    }
}