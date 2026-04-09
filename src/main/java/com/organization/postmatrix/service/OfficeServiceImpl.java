package com.organization.postmatrix.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.organization.postmatrix.model.Office;
import com.organization.postmatrix.repository.OfficeRepository;
@Service
public class OfficeServiceImpl implements OfficeService{
	@Autowired
	OfficeRepository officeRepository;
	
	@Override 
	public List<Office> getAllOffices(){
		return officeRepository.findAll();
	}
	@Override
	public void saveOffice(Office office) {
		this.officeRepository.save(office);
	}
	
	@Override
	public Office getOfficeById(long id) {
		Optional<Office> optional=officeRepository.findById(id);
		Office office=null;
		if(optional.isPresent()) {
			office=optional.get();
		}
		else {
			throw new RuntimeException("Office not found for id: " + id);
		}
		return office;
	}
	@Override
	public void deleteOfficeById(long id) {
		this.officeRepository.deleteById(id);
	}
	@Override
	public List<Office> getOfficeByDepartmentId(long depId){
		return officeRepository.findOfficesByDepartmentId(depId);
	}
}
