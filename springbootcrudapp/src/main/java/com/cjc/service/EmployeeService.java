package com.cjc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.model.Employee;
import com.cjc.repository.EmployeeRepository;

@Service
public class EmployeeService implements EmployeeServicei {
	
	@Autowired
	EmployeeRepository er;

	@Override
	public void addEmployeeData(Employee emp) {
		
		er.save(emp);
	}

	@Override
	public List<Employee> checkLoginEmployee(String un, String ps) {
		
		if(un.equalsIgnoreCase("admin") && ps.equalsIgnoreCase("admin"))
		{
			List <Employee> list = (List<Employee>) er.findAll();
			return list;
		}
		else 
		{
			List<Employee> list = er.findByUsernameAndPassword(un,ps);
			return list;
		}
		
	}

	@Override
	public List<Employee> deleteEmployee(int id) {
		
		er.deleteById(id);
		List<Employee> list = (List<Employee>) er.findAll();
		
		return list;
	}

	@Override
	public Employee getSingleEmployee(int id) {
		
		Optional<Employee>  op = er.findById(id);   //option<> is used to handel NullPointerException if the id is null		
												   //it is introduced in java 1.8 version
		if(op.isPresent()) 
		{
			Employee emp = op.get();
			return emp;
		}
		
		return null;
	}

	@Override
	public List<Employee> updateEmployee(Employee employee) {
		er.save(employee);
		List<Employee> list =(List<Employee>) er.findAll();
		return list;
	}

	
}
