package com.employee.EmpDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.empEntity.Employee;
import com.employee.empRepository.EmpRepository;
@Repository
public class EmpDao {
	@Autowired
	EmpRepository er;
	public String postData(List<Employee> e){
	er.saveAll(e);
	return "Saved successfully";
	}
	public Employee getData(int a) {
		Employee e=er.findById(a).get();
		return e;
	}
	public List<Employee>getData1()
	{
		List<Employee>e=er.findAll();
		return e;
	}
	public List<Employee> getNew()
	{
		List<Employee>e=er.findAll();
		return e;
	}
	public String putData(Employee e,Integer a)
	{
		Employee x=er.findById(a).get();
		x.setName(e.getName());
		x.setSalary(e.getSalary());
		x.setExperience(e.getExperience());
		x.setGender(e.getGender());
		er.save(x);
		return "updated successfully";
	}
	public String patchData(Employee e,Integer a)
	{
		Employee x=er.findById(a).get();
		x.setExperience(e.getExperience());
	
		er.save(x);
		return "updated successfully";
	}
	public String deleteData(Integer a)
	{
		er.deleteById(a);
		return "deleted successfully";
	}
	public Integer getMax()
	{
		return er.getMax();
		
	}
	public List<Employee> getObj()
	
	{
		return er.getObj();	
		
	}
	public List<Employee>getEmp(Integer a)
	{
		return er.getEmp(a);
	}
	public List<Employee>getNames2(String a)
	
	{
		return er.getNames2(a);
	}
	
}
