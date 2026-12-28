package com.dev.ems.service;

import java.util.List;

import com.dev.ems.dto.EmployeeDTO;

public interface EmployeeService {
	EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
	
	EmployeeDTO getEmployeeById(Long employeeId);
	
	List<EmployeeDTO> getAllEmployees();
	
	EmployeeDTO updateEmployee(Long employeeId,EmployeeDTO updatedEmployee);

	void deleteEmployee(Long employeeId);
}
