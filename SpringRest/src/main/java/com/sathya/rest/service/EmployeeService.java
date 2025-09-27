package com.sathya.rest.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sathya.rest.Model.Employee;
import com.sathya.rest.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
     @Autowired
     EmployeeRepository employeeRepository;
	//private CrudRepository<Employee, Long> employeeRespository;
     
    public Employee saved(Employee employee) {

    	//1 name normalization (first letter uppercase rest lowercase)
    	String name = employee.getName();
    	if(name != null && !name.trim().isEmpty()) {
    		name = name.trim();
    		name = name.substring(0,1).toUpperCase()+ name.substring(1).toLowerCase();
    		employee.setName(name);
    	}
    	else {
    		throw new RuntimeException("Name cannot be null or empty");
    		
    	}
      // 1. Department validation + normalization
            String dept = employee.getDept();
            if (dept != null && !dept.trim().isEmpty()) {
              dept = dept.trim();

            if (dept.equalsIgnoreCase("HR")) {
                dept = "HR";
            } 
            else if (dept.equalsIgnoreCase("Developer")) {
                dept = "Developer";
            } else if (dept.equalsIgnoreCase("Tester")) {
                dept = "Tester";
            } else {
                throw new RuntimeException("Department is not valid. Allowed: HR, Developer, Tester");
            }
            employee.setDept(dept);
            } else {
              throw new RuntimeException("Department cannot be null or empty");
             }

          // 2. Salary rules
          double salary = employee.getSalary();

        // Bonus if salary > 30000 (10%)
          if (salary > 30000) {
            salary = salary + (salary * 0.10);
        }
          
        // PF deduction 5%
        salary = salary - (salary * 0.05);

        // Tax deduction 30%
        salary = salary - (salary * 0.30);

        employee.setSalary(salary);

        // 3. Gender normalization
        String gender = employee.getGender();
        if (gender != null && !gender.trim().isEmpty()) {
            gender = gender.trim();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("M")) {
                employee.setGender("M");
            } else if (gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("F")) {
            	employee.setGender("F");
            }
           else {
                throw new RuntimeException("Gender is not valid. Allowed: Male/Female or M/F");
          } 
    }   else {
            throw new RuntimeException("Gender cannot be null or empty");
        }

        // Save to repository and return
        return employeeRepository.save(employee);
    }

	public List<Employee> getAllEmployee() {
		List<Employee> employee = employeeRepository.findAll();
		return employee;
	}
	//Get Element by Id
	public Employee getEmpbyId(Long id) {
		Optional<Employee> optEmployee = employeeRepository.findById(id);
		return optEmployee.orElseThrow(() -> new RuntimeException("Employee with"+id+"not found"));
	}
	//Delete element by id
	public void deleteById(Long id) {
		
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		}
		else {
			throw new RuntimeException("not Found");
			
		}
	}
	
	public Employee updateById(Long id, Employee updatedEmployeeDetails) {
		//find the employee by id
		Optional <Employee> optionalEmployee = employeeRepository.findById(id);
		
		//update the exsiting employee with updateemployeeDetails
		Employee existingEmployee = optionalEmployee.orElseThrow(()-> new RuntimeException("Employee Not Found With id "+id));
		
		existingEmployee.setName(updatedEmployeeDetails.getName());
		existingEmployee.setSalary(updatedEmployeeDetails.getSalary());
		existingEmployee.setDept(updatedEmployeeDetails.getDept());
		existingEmployee.setGender(updatedEmployeeDetails.getGender());
		
		//save the details
		return employeeRepository.save(existingEmployee);
	}

	public Employee saveEmployeeData(Employee employee) {
		
		Employee savedEmployee = employeeRepository.save(employee);
		
		return savedEmployee;
	}
	public Employee updateSpicificEmpData(Long id, Map<String, Object> updateDetails) {
	    // Based on the id get the Employee 
	    Optional<Employee> optionalEmployee = employeeRepository.findById(id);
	    Employee existingEmp = optionalEmployee
	            .orElseThrow(() -> new RuntimeException("Employee Not Found With id " + id));

	    // update the existing employee with new details
	    updateDetails.forEach((k, v) -> {
	        switch (k) {
	            case "name":
	                existingEmp.setName((String) v);
	                break;
	            case "salary":
	                existingEmp.setSalary((Double) v);
	                break;
	            case "dept":
	                existingEmp.setDept((String) v);
	                break;
	            case "gender":
	                existingEmp.setGender((String) v);
	                break;
	            default:
	                throw new IllegalArgumentException("Invalid field: " + k);
	        }
	    });

	    // save updated employee
	    return employeeRepository.save(existingEmp);
	}
	
	
	
	
	
	//saving multiple Employees post
    public List<Employee> saveAllEmps(List<Employee> employee){
    	return employeeRepository.saveAll(employee);
    }
    	
    	//Get all employee count
    	public Integer getAllCountEmps() {
    		Integer count = (int) employeeRepository.count();
    		return count;
    		
    	}
    	
    	//Delete all employees
    	public void deleteAllEmps() {
    		
    		employeeRepository.deleteAll();
    	}
    
    	
}

