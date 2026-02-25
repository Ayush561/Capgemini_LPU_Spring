package com.SpringHibernate.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.SpringHibernate.ProjectConfiguration;
import com.SpringHibernate.DAO.EmployeeDAO;
import com.SpringHibernate.DTO.Employee;


public class Main {
	
	//Single Ton --> one object
	//SingleTon is a type of Scope in which there will be only one object no matter how many objects you'll create.
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(ProjectConfiguration.class);
		
//		Employee e1 = ioc.getBean(Employee.class);
//		
//		Employee e2 = ioc.getBean(Employee.class);
//		
//		//This will set e1 name and e2 name as Miller because ioc creates singleton object. That's why e1==e2 will give true
//		//if we are not using @Scope("prototype") annotation
//		e2.setName("Miller");
//		
//		
//		//It will give True as ioc creates Singleton Object, To correct it We use @Scope("prototype)" on the Employee class.
//		//After using scope annotation they will become 2 different objects and not one.
//		System.out.println(e1==e2);
//		//Now it will give false.
//		
//		
//		EmployeeDAO dao = ioc.getBean(EmployeeDAO.class);
//
//        
//        e1.setId(1);
//        e1.setName("Ayush");
//        e1.setSalary(40000);
//        //dao.insert(e1);
//
//       
//        Employee found = dao.findById(1);
//        if (found != null) {
//            System.out.println("Found: " + found);
//        } else {
//            System.out.println("Employee not found");
//        }
//
//       
//        Employee e3 = new Employee();
//        e3.setId(1);
//        e3.setName("Ayush Kumar");
//        e3.setSalary(45000);
//        //dao.update(e3);
//
//        
//        //dao.delete(1);
//
//        
//        Employee afterDelete = dao.findById(1);
//        if (afterDelete == null) {
//            System.out.println("Employee deleted successfully");
//        } else {
//            System.out.println("Employee still exists");
//        }

        
        //Now to close the ioc, close() method is present in AnnotationConfigApplicationContext and not in ApplicationContext so we need to downcast it
        AnnotationConfigApplicationContext ac = (AnnotationConfigApplicationContext)ioc;
        ac.close();
		
	}

}
