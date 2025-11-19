package com.employee.empRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.empEntity.Employee;

public interface EmpRepository extends JpaRepository<Employee,Integer> {
	@Query (value="SELECT max(salary) from employee.employee",nativeQuery=true)
	public Integer getMax();
	
	@Query(value="SELECT * from employee.employee where salary=(select max(salary) from employee.employee)",
			nativeQuery=true)
	
	public List<Employee> getObj();
	
	@Query(value="SELECT * from employee.employee where salary=?1",nativeQuery=true)
	public List<Employee>getEmp(Integer a);
	
	@Query(value="SELECT * from employee.employee where name=?1",nativeQuery=true)
	public List<Employee>getNames2(String a);
	
		
	 

}
