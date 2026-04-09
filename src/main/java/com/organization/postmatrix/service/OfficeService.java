package com.organization.postmatrix.service;
import java.util.List;
import com.organization.postmatrix.model.Office;

public interface OfficeService {
	List<Office> getAllOffices();
	void saveOffice(Office office);
	Office getOfficeById(long id);
	void deleteOfficeById(long id);
	List<Office> getOfficeByDepartmentId(long depId);
}
