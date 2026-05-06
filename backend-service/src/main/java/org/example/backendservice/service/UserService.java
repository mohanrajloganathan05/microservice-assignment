package org.example.backendservice.service;

import org.example.backendservice.entity.UserData;
import org.example.backendservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserData save(UserData data) {
        return repository.save(data);
    }

    public List<UserData> fetchAll() {
        return repository.findAll();
    }
}