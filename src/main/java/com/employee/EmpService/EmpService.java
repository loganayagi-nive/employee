package com.employee.EmpService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.EmpDao.EmpDao;
import com.employee.empEntity.Employee;
import com.employee.globalexceptionhandler.NameNotFoundException;
@Service
public class EmpService {
	@Autowired
	EmpDao ed;
	public String postData(List<Employee> e) {
	return ed.postData(e);
	}
	public Employee getData(int a) {
		return ed.getData(a);
	}
	public List<Employee> getData1()
	{
		return ed.getData1();
	}
	public List<Employee> getNew()
	{
		return ed.getNew();
	}
	
	public String putData(Employee e,Integer a)
	{
		return ed.putData(e,a);
	}
	public String patchData(Employee e,Integer a)
	{
		return ed.patchData(e,a);
	}
	public String deleteData(Integer a)
	{
		return ed.deleteData(a);
	}
	public Integer getMax()
	{
		return ed.getMax();
	}
	public List<Employee> getObj()
	{
		return ed.getObj();
	}
	public List<Employee>getEmp(Integer a)
	{
		return ed.getEmp(a);
	}
	
	
	public List<Employee>getNames2(String a)throws NameNotFoundException
	
	{
		List<Employee>x=ed.getNames2(a);
		if(x.isEmpty())
		{
			throw new NameNotFoundException("Name not found");
		}
		else {
			return ed.getNames2(a);
		}
	}
	

}
