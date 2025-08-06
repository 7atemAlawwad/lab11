package com.example.blogsystem.Repository;

import com.example.blogsystem.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    Post findPostById(Integer id);

    @Query("select p from Post p where p.userId=?1")
    List<Post> getAllPostByUserId(Integer userId);

    List<Post> findPostByTitle(String title);

    @Query("select p from Post p where p.publish_date < ?1")
    List<Post> getAllPostBeforeDateByDate(LocalDateTime date);

    List<Post> findPostByCategoryId(Integer categoryId);


}
