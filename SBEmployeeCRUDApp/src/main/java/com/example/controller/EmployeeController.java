package com.example.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Employee;
import com.example.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController 
{
	@Autowired
	private EmployeeService service;
	
	@GetMapping
	public List<Employee> getAll()
	{
		return service.getAllEmployees();
	}
	
	@PostMapping
	public String save(@RequestBody Employee employee)
	{
		service.saveEmployee(employee);
		return "Saved successfully";
	}
	
	@GetMapping("/{id}")
	public Employee getById(@PathVariable Long id)
	{
		return service.getEmployeeById(id);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id)
	{
		service.deleteEmployee(id);
		return "Deleted successfully";
	}
}