package com.organization.postmatrix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.data.domain.Page;

import com.organization.postmatrix.model.Department;
import com.organization.postmatrix.model.Office;
import com.organization.postmatrix.model.Post;
import com.organization.postmatrix.service.DepartmentService;
import com.organization.postmatrix.service.OfficeService;
import com.organization.postmatrix.service.PostService;
import com.organization.postmatrix.service.DesignationService; 

@Controller
public class MatrixController {

    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private OfficeService officeService;
    
    @Autowired
    private PostService postService;
    
    @Autowired
    private DesignationService designationService;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listDepartments", departmentService.getAllDepartments());
        return "index";
    }
    
    @PostMapping("/savePost")
    public String saveMatrixPost(
            @RequestParam("department_id") long depId,
            @RequestParam("office_id") long officeId,
            @RequestParam("post_name") String postName,
            @RequestParam("no_of_positions") int positions) {
        
        Department selectedDepartment = departmentService.getDepartmentById(depId);
        Office selectedOffice = officeService.getOfficeById(officeId);
        
        Post newPost = new Post();
        newPost.setPost_name(postName);
        newPost.setNo_of_positions(positions);
        newPost.setDepartment(selectedDepartment);
        newPost.setOffice(selectedOffice);
        
        postService.savePost(newPost);
        return "redirect:/";
    }

    @GetMapping("/showPosts")
    public String showPostsPage(Model model) {
        return findPaginated(1, model); 
    }

    @GetMapping("/page/{pageNo}")
    public String findPaginated(@PathVariable(value = "pageNo") int pageNo, Model model) {
        int pageSize = 10; // Exactly 10 entries per page!
        
        Page<Post> page = postService.findPaginated(pageNo, pageSize);
        List<Post> listPosts = page.getContent();
        
        // Pass all the math variables to the HTML page so Bootstrap can draw the buttons
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("listPosts", listPosts);
        
        return "posts";
    }

    @GetMapping("/deletePost/{id}")
    public String deletePost(@PathVariable(value = "id") long id) {
        postService.deletePostById(id);
        return "redirect:/showPosts";
    }

    @GetMapping("/editPost/{id}")
    public String showUpdateForm(@PathVariable(value = "id") long id, Model model) {
        Post post = postService.getPostById(id);
        model.addAttribute("post", post);
        
        model.addAttribute("listDepartments", departmentService.getAllDepartments());
        model.addAttribute("currentOffices", officeService.getOfficeByDepartmentId(post.getDepartment().getDep_id()));
        model.addAttribute("currentDesignations", designationService.getDesignationsByOfficeId(post.getOffice().getOffice_id()));
        
        return "update_post"; 
    }

    @PostMapping("/updatePost")
    public String updateMatrixPost(
            @RequestParam("post_id") long postId,
            @RequestParam("department_id") long depId,
            @RequestParam("office_id") long officeId,
            @RequestParam("post_name") String postName,
            @RequestParam("no_of_positions") int positions) {
        
        Post existingPost = postService.getPostById(postId);
        
        existingPost.setDepartment(departmentService.getDepartmentById(depId));
        existingPost.setOffice(officeService.getOfficeById(officeId));
        existingPost.setPost_name(postName);
        existingPost.setNo_of_positions(positions);
        
        postService.savePost(existingPost);
        
        return "redirect:/showPosts";
    }
}