package com.codemyth.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codemyth.exception.EmployeeNotFoundException;
import com.codemyth.model.Employee;
import com.codemyth.repository.EmployeeRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Tag(name="EmployeeController",description="To perform operation on Employee")
public class EmployeeController {

	@Autowired
	EmployeeRepository employeeRepository;

	
   @Operation(
		   summary = "POST operation on Employee",
		   description = "it is used to save employee object in database"
		   )	
	@PostMapping("/employees")
	public String createNewEmployee(@Valid @RequestBody  Employee employee) {
		employeeRepository.save(employee);
		return "Employee Created in database";
	}
   
   @Operation(
		   summary = "GET operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getAllEmployees() {
		List<Employee> empList = new ArrayList<>();
		employeeRepository.findAll().forEach(empList::add);
		return new ResponseEntity<List<Employee>>(empList, HttpStatus.OK);
	}

   @Operation(
		   summary = "GET operation on Employee",
		   description = "it is used to save employee object in database"
		   ) 
   @GetMapping("/employees/{empid}")
   public ResponseEntity<Employee> getEmployeeById(@PathVariable long empid) {
       Employee emp = employeeRepository.findById(empid)
           .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + empid + " not found"));
       
       return new ResponseEntity<>(emp, HttpStatus.OK); // Use OK (200) instead of FOUND (302)
   }


   @Operation(
		   summary = "PUT operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@PutMapping("/employees/{empid}")
	public String updateEmployeeById(@PathVariable long empid, @RequestBody Employee employee) {
		Optional<Employee> emp = employeeRepository.findById(empid);
		if (emp.isPresent()) {
			Employee existEmp = emp.get();
			existEmp.setEmpage(employee.getEmpage());
			existEmp.setEmpcity(employee.getEmpcity());
			existEmp.setEmpname(employee.getEmpname());
			existEmp.setEmpemail(employee.getEmpemail());
			existEmp.setEmpsalary(employee.getEmpsalary());
			employeeRepository.save(existEmp);
			return "Employee Details against Id " + empid + " updated";
		} else {
			return "Employee Details does not exist for empid " + empid;
		}
	}
   
   @Operation(
		   summary = "DELETE operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@DeleteMapping("/employees/{empid}")
	public String deleteEmployeeByEmpId(@PathVariable Long empid) {
		employeeRepository.deleteById(empid);
		return "Employee Deleted Successfully";
	}
   
 
   
   @Operation(
		   summary = "DELETE operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@DeleteMapping("/employees")
	public String deleteAllEmployee() {
		employeeRepository.deleteAll();
		return "Employee deleted Successfully..";
	}
   
   
   @Operation(
		   summary = "GET operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@GetMapping("/employees/empcity")
	public ResponseEntity<Employee> getEmployeeByempcity(@RequestParam("emp_city") String emp_city) {
		Employee emp = employeeRepository.findByEmpcity(emp_city);
		return new ResponseEntity<Employee>(emp, HttpStatus.FOUND);
	}
	
   @Operation(
		   summary = "GET operation on Employee",
		   description = "it is used to save employee object in database"
		   )
	@GetMapping("/employee/employeeGreaterThan")
	public ResponseEntity<List<Employee>> getEmployeeGreaterThan(@RequestParam("emp_age") int emp_age){
		Optional<List<Employee>> empList = employeeRepository.findByEmpageGreaterThan(emp_age);
		return new ResponseEntity<List<Employee>>(empList.get(), HttpStatus.FOUND);
	}
}
