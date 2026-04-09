package com.organization.postmatrix.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.organization.postmatrix.model.Post;
import com.organization.postmatrix.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private PostRepository postRepository;
    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
    @Override
    public void savePost(Post post) {
        this.postRepository.save(post);
    }
    @Override
    public Post getPostById(long id) {
        Optional<Post> optional = postRepository.findById(id);
        Post post = null;
        if (optional.isPresent()) {
            post = optional.get();
        } else {
            throw new RuntimeException("Post not found for id :: " + id);
        }
        return post;
    }
    @Override
    public void deletePostById(long id) {
        this.postRepository.deleteById(id);
    }
    @Override
    public Page<Post> findPaginated(int pageNo, int pageSize){
    	Pageable pageable=PageRequest.of(pageNo - 1, pageSize);
    	return this.postRepository.findAll(pageable);
    }
    
}