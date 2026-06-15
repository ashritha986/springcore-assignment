
package com.springcore.repository;

import com.springcore.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    
    private final List<Employee> employeeList = new ArrayList<>();

    public void saveEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public void displayEmployee(Employee employee) {
        System.out.println(employee);
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }
}
