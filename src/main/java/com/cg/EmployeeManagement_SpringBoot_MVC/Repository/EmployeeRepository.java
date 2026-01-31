package com.cg.EmployeeManagement_SpringBoot_MVC.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.EmployeeManagement_SpringBoot_MVC.Entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long>{
	

}
