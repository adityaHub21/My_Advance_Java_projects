package com.aditya.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.entity.Employee;
import com.aditya.service.EmployeeService;

@RestController
@CrossOrigin
public class EmployeeController {
	
	private EmployeeService es ;
	
	public EmployeeController(EmployeeService es) {
		
		this.es = es ;
	}
	
	@PostMapping("save")
    public Employee createEmployee(@RequestBody Employee emp) {
        return es.saveEmployee(emp);
    }

   
    @GetMapping("employees")
    public List<Employee> getAllEmployees() {
        return es.getAllEmployees();
    }

    @GetMapping("employees/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return es.getEmployeeById(id);
    }


    @PutMapping("update/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @RequestBody Employee emp) {
        return es.updateEmployee(id, emp);
    }

    @DeleteMapping("delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return es.deleteEmployee(id);
    }
	
	

}
