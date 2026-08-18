package kh.com.kshrd.demospringdatajpa.repository;

import kh.com.kshrd.demospringdatajpa.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
