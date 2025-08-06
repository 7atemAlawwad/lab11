package com.example.blogsystem.Service;

import com.example.blogsystem.API.ApiException;
import com.example.blogsystem.Model.Comment;
import com.example.blogsystem.Repository.CommentRepository;
import com.example.blogsystem.Repository.PostRepository;
import com.example.blogsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;


    public List<Comment> findAllComment() {
        return commentRepository.findAll();
    }


    public void addComment(Comment comment) {

        if (!postRepository.existsById(comment.getPostId())){
            throw new ApiException("Post does not exist");
        }
        if (!userRepository.existsById(comment.getUserId())){
            throw new ApiException("User does not exist");
        }

        commentRepository.save(comment);
    }

    public void updateComment(Comment comment, Integer id) {
        Comment oldComment = commentRepository.findCommentById(id);

        if (oldComment == null) {
            throw new ApiException("Comment not found");
        }
        oldComment.setContent(comment.getContent());
        oldComment.setPostId(comment.getPostId());
        oldComment.setUserId(comment.getUserId());

        if (!postRepository.existsById(comment.getPostId())){
            throw new ApiException("Post does not exist");
        }
        if (!userRepository.existsById(comment.getUserId())){
            throw new ApiException("User does not exist");
        }

        commentRepository.save(oldComment);
    }

    public void deleteComment(Integer id) {
        Comment comment = commentRepository.findCommentById(id);
        if (comment == null) {
            throw new ApiException("Comment not found");
        }

        commentRepository.delete(comment);
    }

    public List<Comment> findAllCommentByPostId(Integer postId) {
        List<Comment> comments = commentRepository.findAllByPostId(postId);
        if (!postRepository.existsById(postId)) {
            throw new ApiException("Post does not exist");
        }
        if (comments.isEmpty()) {
            throw new ApiException("Comment not found");
        }
        return comments;
    }

    public List<Comment> findAllCommentByUserId(Integer userId) {
        List<Comment> comments = commentRepository.findAllByUserId(userId);
        if (!postRepository.existsById(userId)) {
            throw new ApiException("User does not exist");
        }
        if (comments.isEmpty()) {
            throw new ApiException("Comment not found");
        }
        return comments;
    }

}
