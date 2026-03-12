package com.kp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kp.dto.EmployeeDto;
import com.kp.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
public class DemoController {

	@Autowired
	private EmployeeService empService;

	@GetMapping("/demo")
	public String showDemo() {
		return "Demo";
	}

	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeDto>> getEmployees() {
		List<EmployeeDto> employees = empService.getEmployees();
		return ResponseEntity.status(HttpStatus.OK).body(employees);
	}

	@GetMapping("/employees/{id}")
	public ResponseEntity<EmployeeDto> getEmployee(@PathVariable int id) {
		EmployeeDto employeeById = empService.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(employeeById);
	}

	@PostMapping("/employees")
	public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody @Valid EmployeeDto empDto) {
		System.out.println(empDto);
		EmployeeDto employee = empService.addEmployee(empDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(employee);
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<Boolean> removeEmployee(@PathVariable int id) {
		Boolean removeEmployee = empService.removeEmployee(id);
		if(removeEmployee) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(removeEmployee);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(removeEmployee);
	}

}
