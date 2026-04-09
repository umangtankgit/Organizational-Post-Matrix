package com.organization.postmatrix.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.organization.postmatrix.model.Post;
@Repository
public interface PostRepository extends JpaRepository<Post, Long>{

}
