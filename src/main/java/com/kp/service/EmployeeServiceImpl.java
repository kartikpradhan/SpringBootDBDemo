package com.kp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kp.dto.EmployeeDto;
import com.kp.entity.EmployeeEntity;
import com.kp.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public List<EmployeeDto> getEmployees() {
		List<EmployeeEntity> employees = employeeRepository.findAll();
		List<EmployeeDto> empDtos = new ArrayList<>();
		for (EmployeeEntity emp : employees) {
			EmployeeDto dto = new EmployeeDto(emp.getId(), emp.getName(), emp.getAge());
			empDtos.add(dto);
		}

		return empDtos;
	}

	@Override
	public EmployeeDto getEmployeeById(int id) {
		Optional<EmployeeEntity> emp = employeeRepository.findById(id);
		EmployeeDto dto = new EmployeeDto();
		if (emp.isPresent()) {
			dto.setId(emp.get().getId());
			dto.setName(emp.get().getName());
			dto.setAge(emp.get().getAge());
		}
		return dto;
	}

	@Override
	public EmployeeDto addEmployee(EmployeeDto employeeDto) {

		EmployeeEntity entity = new EmployeeEntity();
		entity.setName(employeeDto.getName());
		entity.setAge(employeeDto.getAge());
		employeeRepository.save(entity);
		return employeeDto;
	}

	@Override
	public Boolean removeEmployee(int id) {
		boolean existsById = employeeRepository.existsById(id);
		if(existsById) {
			employeeRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
