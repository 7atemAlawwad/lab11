package com.example.blogsystem.Repository;

import com.example.blogsystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findUsersById(Integer id);

    @Query("select u from User u where u.username = ?1 AND u.password=?2 AND u.email=?3")
    User checkUsernameAndPasswordAndEmail(String username, String password, String email);

    @Query("select u from User u where u.registration_date < ?1")
    List<User> getAllUserBeforeDate(LocalDate date);
}
