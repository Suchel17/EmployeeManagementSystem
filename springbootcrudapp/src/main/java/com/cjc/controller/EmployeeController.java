package com.cjc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.model.Employee;
import com.cjc.service.EmployeeServicei;

@Controller
public class EmployeeController {
	
	@Autowired
	EmployeeServicei esi;
	
	@RequestMapping("/")
	public String preLogin()
	{
		return "login";
	}
	
	@RequestMapping("register")
	public String preRegister()
	{
		return "register";
	}
	
	@RequestMapping("reg")
	public String saveEmployee(@ModelAttribute Employee employee)
	{
		esi.addEmployeeData(employee);
		return "login";
	}
	
	@RequestMapping("login")
	public String loginEmployee(@RequestParam ("username") String un, @RequestParam ("password") String ps, Model m)
	{
		
		System.out.println("username: "+un +"  "+"password: "+ps);
		
		List<Employee> list = esi.checkLoginEmployee(un, ps);
		
		if(list!=null) 
		{
			m.addAttribute("data" ,list);
		}
		return "success";	
	}
	
	@RequestMapping("delete")
	public String deleteEmployee(@RequestParam("id") int id, Model m )
	{
		List<Employee> list = esi.deleteEmployee(id);
		m.addAttribute("data", list);
		
		return "success";
	}
	
	@RequestMapping("edit")
	public String editEmployee(@RequestParam("id") int id, Model m) {
		
		Employee emp = esi.getSingleEmployee(id);
		m.addAttribute("e",emp);
		
		return "edit";
		
	}
	
	@RequestMapping("update")
	public String updateEmployeeData(@ModelAttribute Employee employee ,Model m)
	{
	  	List<Employee> list= esi.updateEmployee(employee);
		
		m.addAttribute("data",list);
		return "success";
		
	}
	
}
