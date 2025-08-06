package com.example.blogsystem.Controller;

import com.example.blogsystem.API.ApiResponse;
import com.example.blogsystem.Model.Post;
import com.example.blogsystem.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPost() {
        return ResponseEntity.status(200).body(postService.findAllPost());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@Valid @RequestBody Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@Valid @RequestBody Post post, Errors errors, @PathVariable Integer id) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.updatePost(post, id);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
    }

    @GetMapping("/get-post-by-userid")
    public ResponseEntity<?> getPostByUserId(@RequestParam Integer userId) {
        return ResponseEntity.status(200).body(postService.getAllPostByUserId(userId));
    }

    @GetMapping("/get-post-by-title")
    public ResponseEntity<?> getPostByTitle(@RequestParam String title) {
        return ResponseEntity.status(200).body(postService.getAllPostByTitle(title));
    }

    @GetMapping("/get-post-bydate")
    public ResponseEntity<?> getAllPostBeforeDateByDate(@RequestParam LocalDateTime date) {
        return ResponseEntity.status(200).body(postService.getAllPostBeforeDateByDate(date));
    }

    @GetMapping("/get-post-by-categoryid")
    public ResponseEntity<?> getPostByCategoryId(@RequestParam Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getAllPostByCategoryId(categoryId));
    }

}
