package com.organization.postmatrix.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.organization.postmatrix.model.Designation;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Long> {

    @Query("SELECT d FROM Designation d WHERE d.office.office_id = :id")
    List<Designation> findDesignationsByOfficeId(@Param("id") long id);

}