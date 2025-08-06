package com.example.blogsystem.Service;

import com.example.blogsystem.API.ApiException;
import com.example.blogsystem.Model.User;
import com.example.blogsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> findAllUser() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public void updateUser(User user, Integer id) {
        User oldUser = userRepository.findUsersById(id);

        if (oldUser == null) {
            throw new ApiException("User not found");
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User user = userRepository.findUsersById(id);
        if (user == null) {
            throw new ApiException("User not found");
        }

        userRepository.delete(user);
    }

    public void checkUsernameAndPasswordAndEmail(String username, String password, String email) {
        User userCheck = userRepository.checkUsernameAndPasswordAndEmail(username, password, email);
        if (userCheck == null) {
            throw new ApiException("User not found");
        }
    }

    public List<User> getAllUserBeforeDate(LocalDate date) {
        List<User> userList = userRepository.getAllUserBeforeDate(date);
        if (userList.isEmpty()) {
            throw new ApiException("User not found");
        }
        return userList;
    }
}
