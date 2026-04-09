package com.organization.postmatrix.service;
import java.util.List;
import com.organization.postmatrix.model.Post;
import org.springframework.data.domain.Page;
public interface PostService {
    
    List<Post> getAllPosts();
    void savePost(Post post);
    Post getPostById(long id);
    void deletePostById(long id);
    Page<Post> findPaginated(int pageNo, int pageSize);
}