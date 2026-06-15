package com.springcore.app;

import com.springcore.model.Employee;
import com.springcore.service.EmployeeService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeManagement {
    public static void main(String[] args) {
      
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        EmployeeService employeeService = (EmployeeService) context.getBean("employeeService");

        Employee emp1 = (Employee) context.getBean("employee");
        
        emp1.setEmployeeId(101);
        emp1.setEmployeeName("Tom");
        emp1.setDepartment("Sales");
        emp1.setSalary(40000);
        employeeService.addEmployee(emp1);
        context.close();
    }
}

