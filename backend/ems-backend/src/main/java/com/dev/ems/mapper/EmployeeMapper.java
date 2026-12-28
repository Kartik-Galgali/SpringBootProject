package com.dev.ems.mapper;

import com.dev.ems.dto.EmployeeDTO;
import com.dev.ems.entity.Employee;

public class EmployeeMapper {

	public static EmployeeDTO mapToDTO(Employee employee) {
		return new EmployeeDTO(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmail()
		);
	}
	
	public static Employee mapToEmployee(EmployeeDTO employeeDTO) {
		return new Employee(
				employeeDTO.getId(),
				employeeDTO.getFirstName(),
				employeeDTO.getLastName(),
				employeeDTO.getEmail()
		);
	}
}
