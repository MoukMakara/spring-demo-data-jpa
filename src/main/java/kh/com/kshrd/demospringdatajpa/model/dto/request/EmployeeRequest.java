package kh.com.kshrd.demospringdatajpa.model.dto.request;

import kh.com.kshrd.demospringdatajpa.model.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Double salary;

    public Employee toEntity(){
        return Employee.builder()
                .firstName(this.firstName)
                .lastName(this.lastName)
                .email(this.email)
                .phoneNumber(this.phoneNumber)
                .salary(this.salary)
                .build();
    }

    public Employee toEntity(Long id){
        return Employee.builder()
                .id(id)
                .firstName(this.firstName)
                .lastName(this.lastName)
                .email(this.email)
                .phoneNumber(this.phoneNumber)
                .salary(this.salary)
                .build();
    }
}
