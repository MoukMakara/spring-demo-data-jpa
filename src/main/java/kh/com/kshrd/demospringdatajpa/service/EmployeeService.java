package kh.com.kshrd.demospringdatajpa.service;

import kh.com.kshrd.demospringdatajpa.model.dto.request.EmployeeRequest;
import kh.com.kshrd.demospringdatajpa.model.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(EmployeeRequest request);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployeeById(Long id, EmployeeRequest request);

    void deleteEmployeeById(Long id);
}
