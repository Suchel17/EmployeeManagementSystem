package com.cjc.service;

import java.util.List;

import com.cjc.model.Employee;

public interface EmployeeServicei {
	
	public void addEmployeeData(Employee emp);
	public List<Employee> checkLoginEmployee(String un, String ps);
	public List<Employee> deleteEmployee(int id);
	public Employee getSingleEmployee(int id);
	public List<Employee> updateEmployee(Employee employee);
	
	
}
