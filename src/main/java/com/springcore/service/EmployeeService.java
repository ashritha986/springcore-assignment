package com.springcore.service;

import com.springcore.model.Employee;
import com.springcore.repository.EmployeeRepository;

public class EmployeeService {

    private EmployeeRepository employeeRepository;
    public EmployeeService() {
		
	}

	public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeRepository getEmployeeRepository() {
		return employeeRepository;
	}

	public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee) {
        employeeRepository.saveEmployee(employee);
        System.out.println("Employee Added Successfully");
        System.out.println();
        System.out.println("Employee Details");
        employeeRepository.displayEmployee(employee);
        System.out.println("--------------------------------");
    }
    
    public void init() {
        System.out.println("[Lifecycle] EmployeeService Bean is initialized.");
    }

    public void destroy() {
        System.out.println("[Lifecycle] EmployeeService Bean is about to be destroyed.");
    }
}
