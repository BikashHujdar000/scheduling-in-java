package com.bikash.scheduling.Service;


import com.bikash.scheduling.entities.User;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id);
    User getUserByEmail(String email);
    User updateUser(Long id, User user);
    void deleteUser(Long id);

}
