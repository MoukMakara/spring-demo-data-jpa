package kh.com.kshrd.demospringdatajpa.service.serviceImpl;

import kh.com.kshrd.demospringdatajpa.model.dto.request.EmployeeRequest;
import kh.com.kshrd.demospringdatajpa.model.entity.Employee;
import kh.com.kshrd.demospringdatajpa.repository.EmployeeRepository;
import kh.com.kshrd.demospringdatajpa.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(EmployeeRequest request) {
        Employee employee = new Employee();
        return employeeRepository.save(request.toEntity());
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }

    @Override
    public Employee updateEmployeeById(Long id, EmployeeRequest request) {
        return employeeRepository.save(request.toEntity(id));
    }

    @Override
    public void deleteEmployeeById(Long id) {
        employeeRepository.deleteById(id);
    }
}
