package com.organization.postmatrix.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.organization.postmatrix.model.Office;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
@Repository
public interface OfficeRepository extends JpaRepository<Office, Long>{
	@Query("SELECT o FROM Office o WHERE o.department.dep_id=:id")
	List<Office> findOfficesByDepartmentId(@Param("id") long id);
}
