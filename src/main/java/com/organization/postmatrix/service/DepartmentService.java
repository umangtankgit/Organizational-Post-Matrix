package com.organization.postmatrix.service;
import java.util.List;
import com.organization.postmatrix.model.Department;
public interface DepartmentService{
	List<Department> getAllDepartments();
	void saveDepartment(Department department);
	Department getDepartmentById(long id);
	void deleteDepartmentById(long id);
}
