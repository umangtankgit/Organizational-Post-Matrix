package com.organization.postmatrix.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.organization.postmatrix.model.Designation;
import com.organization.postmatrix.repository.DesignationRepository;
@Service
public class DesignationServiceImpl implements DesignationService{
	@Autowired
	DesignationRepository designationRepository;
	
	@Override
	public List<Designation> getAllDesignations(){
		return designationRepository.findAll();
	}
	@Override
	public void saveDesignation(Designation designation) {
		this.designationRepository.save(designation);
	}
	@Override
	public Designation getDesignationById(long id) {
		Optional<Designation> optional=designationRepository.findById(id);
		Designation designation=null;
		if(optional.isPresent()) {
			designation=optional.get();
		}
		else {
			throw new RuntimeException("Designation not found for id: "+id);
		}
		return designation;
	}
	@Override
	public void deleteDesignationById(long id) {
		this.designationRepository.deleteById(id);
	}
	@Override
	public List<Designation> getDesignationsByOfficeId(long officeId){
		return designationRepository.findDesignationsByOfficeId(officeId);
	}
}
