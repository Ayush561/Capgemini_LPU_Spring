package com.SpringHibernate.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.SpringHibernate.DAO.EmployeeDAO_Using_JPAUtil;
import com.SpringHibernate.DTO.Employee;

public class EmployeeServiceUsing_EmployeeDAOJPAUtil {
	
	@Autowired
	EmployeeDAO_Using_JPAUtil dao;
	
	public void insertEmployee(Employee e) {
		if(dao.findById(e.getId())==null) {
			dao.insert(e);
		}
		else {
			System.out.println("Data already exists");
		}
	}

}
