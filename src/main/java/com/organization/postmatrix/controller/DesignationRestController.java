package com.organization.postmatrix.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.organization.postmatrix.model.Designation;
import com.organization.postmatrix.service.DesignationService;

@RestController
public class DesignationRestController {

    @Autowired
    private DesignationService designationService;

    @GetMapping("/api/designations/{officeId}")
    public List<Designation> getDesignationsByOffice(@PathVariable long officeId) {
        
        return designationService.getDesignationsByOfficeId(officeId);
    }
}