package org.example.backendservice.controller;

import org.example.backendservice.entity.UserData;
import org.example.backendservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public UserData save(@RequestBody UserData data) {
        return service.save(data);
    }

    @GetMapping("/fetch")
    public List<UserData> fetch() {
        return service.fetchAll();
    }
}