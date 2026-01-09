package in.sp.main.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entities.Employee;
import in.sp.main.Repository.EmpRepo;

@Service
public class EmployeeService {
	
	@Autowired
	EmpRepo emprepo;
	
	
	public Employee saveEmployee(Employee emp) {
		
		return emprepo.save(emp);
		
	}
	
	public List<Employee> fetchAll() {
		
		
		return emprepo.findAll();
	}
	
	public void findById(int id) {
		
		 emprepo.findById(id);
	}
	
	

}
