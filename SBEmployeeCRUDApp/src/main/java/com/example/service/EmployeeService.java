package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repo;
	
	public List<Employee> getAllEmployees(){
		return repo.findAll();
	}
	
	public void saveEmployee(Employee employee) {
		repo.save(employee);
	}
	
	public Employee getEmployeeById(long id) {
		return repo.findById(id).orElse(null);
	}
	
	public void deleteEmployee(long id) {
		repo.deleteById(id);
	}
	
	public Employee getByEmail(String email) {
		return repo.findByEmail(email);
	}
}