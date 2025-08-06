package com.example.blogsystem.Service;

import com.example.blogsystem.API.ApiException;
import com.example.blogsystem.Model.Category;
import com.example.blogsystem.Model.Post;
import com.example.blogsystem.Repository.CategoryRepository;
import com.example.blogsystem.Repository.PostRepository;
import com.example.blogsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;


    public List<Post> findAllPost() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {

        if (!userRepository.existsById(post.getUserId())){
            throw new ApiException("User does not exist");
        }
        if (!categoryRepository.existsById(post.getCategoryId())){
            throw new ApiException("Category does not exist");
        }

        postRepository.save(post);
    }

    public void updatePost(Post post, Integer id) {
        Post oldPost = postRepository.findPostById(id);

        if (oldPost == null) {
            throw new ApiException("Post not found");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setUserId(post.getUserId());
        oldPost.setCategoryId(post.getCategoryId());

        if (!userRepository.existsById(oldPost.getUserId())) {
            throw new ApiException("User not found");
        }
        if (!categoryRepository.existsById(oldPost.getCategoryId())) {
            throw new ApiException("Category not found");
        }

        postRepository.save(oldPost);
    }

    public void deletePost(Integer id) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            throw new ApiException("Post not found");
        }

        postRepository.delete(oldPost);
    }

    public List<Post> getAllPostByUserId(Integer userId) {
        List<Post> postByUserId = postRepository.getAllPostByUserId(userId);
        if(!userRepository.existsById(userId)){
            throw new ApiException("User does not exist");
        }
        if (postByUserId.isEmpty()) {
            throw new ApiException("User does not have any post");
        }
        return postByUserId;
    }

    public List<Post> getAllPostByTitle(String title) {
        List<Post> postByTitle = postRepository.findPostByTitle(title);
        if(postByTitle.isEmpty()){
            throw new ApiException("Post not found");
        }
        return postByTitle;
    }

    public List<Post> getAllPostBeforeDateByDate(LocalDateTime date) {
        List<Post> postBeforeDateByDate = postRepository.getAllPostBeforeDateByDate(date);
        if(postBeforeDateByDate.isEmpty()){
            throw new ApiException("Post not found");
        }
        return postBeforeDateByDate;
    }

    public List<Post> getAllPostByCategoryId(Integer categoryId) {
        List<Post> postByCategoryId = postRepository.findPostByCategoryId(categoryId);
        if(postByCategoryId.isEmpty()){
            throw new ApiException("Post not found");
        }
        return postByCategoryId;
    }




}
