package com.example.demo.servicess;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Employee;

public interface EmployeeService {
		List<Employee> getAllEmployees();
	    Optional<Employee> getEmployeeById(int id);
	    String addEmployee(Employee emp);
	    String updateEmployee(int id, Employee emp);
	    String deleteEmployeeById(int id);
	    String deleteAllEmployees();
}