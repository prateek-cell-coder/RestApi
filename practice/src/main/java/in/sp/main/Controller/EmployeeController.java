package in.sp.main.Controller;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import in.sp.main.Entities.Employee;
import in.sp.main.Service.EmployeeService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class EmployeeController {

	@Autowired
	EmployeeService empser;
	
	@PostMapping("/save")
	public String saveEmp(@RequestBody Employee emp) {
		
		empser.saveEmployee(emp);
		return "Employee saved successflly";
	}
	
	@GetMapping("/getAll")
	public List<Employee> getAllEmployees() {
		
		
		
		return empser.fetchAll();
	}
	
	@GetMapping("/{id}")
	public void GetById(@PathVariable int id) {
		
		empser.findById(id);
		
	}
	
	
	
	
}
