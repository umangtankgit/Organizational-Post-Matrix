package com.organization.postmatrix.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.organization.postmatrix.model.Office;
import com.organization.postmatrix.service.OfficeService;

@RestController
public class OfficeRestController {

    @Autowired
    private OfficeService officeService;
    @GetMapping("/api/offices/{depId}")
    public List<Office> getOfficesByDepartment(@PathVariable long depId) {
        
        // Return the raw list of offices to the browser as JSON data
        return officeService.getOfficeByDepartmentId(depId);
    }
}
