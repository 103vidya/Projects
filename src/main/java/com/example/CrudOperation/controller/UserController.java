package com.example.CrudOperation.controller;

import com.example.CrudOperation.User;
import com.example.CrudOperation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Create user with designation-based salary
    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        // Set the salary based on the designation when creating the user
        return userService.createUser(user);
    }


    @GetMapping("/{id}")
    public Optional<User> getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    // Raise salary based on designation
    @PutMapping("/{id}/raise-salary")
    public String raiseSalary(@PathVariable Long id) {
        Optional<User> userOpt = userService.raiseSalaryBasedOnDesignation(id);
        if (userOpt.isPresent()) {
            return "Salary raised successfully! New salary: " + userOpt.get().getSalary();
        } else {
            return "User not found!";
        }
    }


    @GetMapping("/exit")
    public String exitApplication() {
        return "Thank you for using the application!";
    }
}
