package com.sheetalandjava.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sheetalandjava.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
