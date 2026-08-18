package kh.com.kshrd.demospringdatajpa.controller;

import kh.com.kshrd.demospringdatajpa.model.dto.request.EmployeeRequest;
import kh.com.kshrd.demospringdatajpa.model.entity.Employee;
import kh.com.kshrd.demospringdatajpa.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequest request){
       return ResponseEntity.status(HttpStatus.CREATED).body(
               employeeService.createEmployee(request)
       );
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.status(HttpStatus.OK).body(
                employeeService.getAllEmployees()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(
                employeeService.getEmployeeById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long id,
                                                          @RequestBody EmployeeRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(
                employeeService.updateEmployeeById(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long id){
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                "Delete employee successfully"
        );
    }

}
