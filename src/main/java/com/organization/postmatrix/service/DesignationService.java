package com.organization.postmatrix.service;
import java.util.List;
import com.organization.postmatrix.model.Designation;
public interface DesignationService{
	List<Designation> getAllDesignations();
	void saveDesignation(Designation designation);
	Designation getDesignationById(long id);
	void deleteDesignationById(long id);
	List<Designation> getDesignationsByOfficeId(long officeId);
}
