package com.sathya.rest.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.rest.Model.Employee;
import com.sathya.rest.service.EmployeeService;

import io.swagger.v3.oas.models.headers.Header;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
     EmployeeService employeeService;

    @GetMapping("/greet")
    public String greet() {
        return "Welcome to REST APIs....";
    }

    //ADD THE NEW EMP OBJECT => (POST)
    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
        
        Employee savedEmployee = employeeService.saveEmployeeData(employee);

        return ResponseEntity .status(HttpStatus.CREATED)
                           .header("info", "data saved successful")
                           .body(savedEmployee);
    }
    
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployee();
        return ResponseEntity.status(HttpStatus.OK)
                             .header("info", "Data retrieved successfully")
                             .body(employees);
    }

    
    //get element by id => (Delete)
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id")Long id){
    	Employee employee = employeeService.getEmpbyId(id);
    	return ResponseEntity.ok(employee);
    }
    
    //Delete Element by id => (Delete)
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id")Long id){
    	  employeeService.deleteById(id);
    	return ResponseEntity.noContent().build();
    }
    
     //Update The Complete Object => (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable("id") Long id, @RequestBody Employee updatedEmployeeDetails){
  	  Employee employee = employeeService.updateById(id, updatedEmployeeDetails);
  	    return    ResponseEntity.status(HttpStatus.OK)
  	                     .header("res" , "updated successfully")
  	                     .body(employee);
  }
    
    @PatchMapping("/{id}")
    public ResponseEntity<Employee> updateSpicificData(
            @PathVariable("id") Long id,
            @RequestBody Map<String, Object> updatedEmployeeDetails) {

        Employee employee = employeeService.updateSpicificEmpData(id, updatedEmployeeDetails);

        return ResponseEntity.status(HttpStatus.OK)
                .header("res", "updated successfully")
                .body(employee);
    }

  	  
  	  
  	  
  	  //***multiples****//
  	  
    //Add multiple Employees post
    @PostMapping("/saveAll")
    public  ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employee){
    	
    	List<Employee> savedemployee= employeeService.saveAllEmps(employee);
    	
    	return  ResponseEntity.ok(savedemployee);
    }
	
    //Get all employee count
    public  ResponseEntity<Integer> getAllEmpCount(){
    	Integer count = employeeService.getAllCountEmps();
    	
    	return ResponseEntity.ok(count);
    }
    
    //delete all employees
    @DeleteMapping("/deleteAll")
    public ResponseEntity<Void> deleteAllEmployees(){
    	
    	employeeService.deleteAllEmps();
    	
    	return ResponseEntity.noContent().build();
    	
    }
}


