package com.kp.service;

import java.util.List;

import com.kp.dto.EmployeeDto;

public interface EmployeeService {
	
	List<EmployeeDto> getEmployees();
	EmployeeDto getEmployeeById(int id);
	EmployeeDto addEmployee(EmployeeDto employeeDto);
	Boolean removeEmployee(int id);
}
