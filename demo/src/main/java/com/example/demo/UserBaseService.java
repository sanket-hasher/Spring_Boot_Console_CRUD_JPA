package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserBaseService {

    private final UserBaseRepository repository;

    public UserBaseService(UserBaseRepository repository) {
        this.repository = repository;
    }

    public UserBase addUser(String name, String email, String password) {
        return repository.save(new UserBase(name, email, password));
    }

    public List<UserBase> getAllUsers() {
        return repository.findAll();
    }

    public UserBase getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public UserBase updateUser(Long id, String name, String email, String password) {
        UserBase user = repository.findById(id).orElse(null);
        if (user != null) {
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            return repository.save(user);
        }
        return null;
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
