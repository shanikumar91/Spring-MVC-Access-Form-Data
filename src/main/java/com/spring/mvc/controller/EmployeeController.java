package com.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.mvc.model.Employee;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
	@RequestMapping("/form")
	public String preet() {
		System.out.println("Hare Ram");
		return "employeeForm";
	}
	
//	Using @RequestParam annotation
//	@PostMapping("/save")
//	public String saveEmployee(@RequestParam("name") String name,
//			                   @RequestParam("department") String department,
//			                   @RequestParam("age") int age, Model model) {
//		
//		Employee emp = new Employee();
//		emp.setName(name);
//		emp.setDepartment(department);
//		emp.setAge(age);
//		
//		model.addAttribute("employee",emp);
//		System.out.println("Hare Hare");
//		return "employeeSuccess";
//	}
	
	
//	Using pick the default value of the input text
//	@PostMapping("/save")
//	public String saveEmployee(@RequestParam(value="name", defaultValue="Govind") String name,
//			                   @RequestParam("department") String department,
//			                   @RequestParam("age") int age, Model model) {
//		
//		Employee emp = new Employee();
//		emp.setName(name);
//		emp.setDepartment(department);
//		emp.setAge(age);
//		
//		model.addAttribute("employee",emp);
//		System.out.println("Hare Hare");
//		return "employeeSuccess";
//	}

	
	
//	Using @ModelAttribute Annotation
	
	@PostMapping("/save")
	public String saveEmployee(@ModelAttribute Employee emp, Model model) {
		model.addAttribute("employee",emp);
		System.out.println("Hare Hare");
		return "employeeSuccess";
	}
}
