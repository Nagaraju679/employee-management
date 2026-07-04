package com.example.emp_management.service;


import com.example.emp_management.entity.Employee;
import com.example.emp_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    public final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
         employeeRepository.findById(id);

         return employeeRepository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee employee){
        Employee existtEmployee = employeeRepository.findById(id).orElse(null);

        if(employee.getEmpName()!=null) {
            existtEmployee.setEmpName(employee.getEmpName());
        }

        if(employee.getCompanyName()!=null) {
            existtEmployee.setCompanyName(employee.getCompanyName());
        }

        if(employee.getSalary()!=null) {
            existtEmployee.setSalary(employee.getSalary());
        }

        if(employee.getAge()!=null) {
            existtEmployee.setAge(employee.getAge());
        }

        return employeeRepository.save(existtEmployee);
    }

//    public String deleteEmployeeById(Long id){
//
//        if(employeeRepository.findById(id).isPresent()) {
//            employeeRepository.deleteById(id);
//            return "Employee Deleted Successfully";
//        }
//        else {
//            return "Employee Not Found!";
//        }
//    }
}
