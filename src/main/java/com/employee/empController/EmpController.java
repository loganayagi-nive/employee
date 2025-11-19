package com.employee.empController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.EmpService.EmpService;
import com.employee.empEntity.Employee;
import com.employee.globalexceptionhandler.NameNotFoundException;
@RestController
public class EmpController {
	@Autowired
	EmpService es;
	@PostMapping(value="postData")
	public String postData(@RequestBody List<Employee> e) {
		
	return es.postData(e);
	}
	@GetMapping(value="getData/{a}")
	public Employee getData(@PathVariable int a)
	{
		return es.getData(a);
	}
	@GetMapping(value="getData1")
	public List<Employee> getData1() {
		
		return es.getData1();
	}
	@GetMapping(value="getNew")
	public List<Employee> getNew()
	{
		return es.getNew();
	}
	
	@PutMapping(value="putData/{a}")
	public String putData(@RequestBody Employee e,@PathVariable Integer a)
	{
		return es.putData(e,a);
	}
	@PatchMapping(value="patchData/{a}")
	public String patchData(@RequestBody Employee e,@PathVariable Integer a)
	{
		return es.patchData(e,a);
	}
	@DeleteMapping(value="deleteData/{a}")
	public String deleteData(@PathVariable Integer a)
	{
		return es.deleteData(a);
		  
	}
	@GetMapping(value="/getMax")
	public Integer getMax()
	{
		return es.getMax();
	}
	@GetMapping(value="getObj")
	public List<Employee> getObj()
	
	{
		return es.getObj();
	}
	@GetMapping(value="getEmp/{a}")
	public List<Employee>getEmp(@PathVariable Integer a)
	{
		return es.getEmp(a);
	}
	@GetMapping("getNames2/{a}")
	public List<Employee>getNames2(@PathVariable String a)throws NameNotFoundException
	{
		return es.getNames2(a);
	}

}
