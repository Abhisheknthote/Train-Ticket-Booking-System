package com.irctc.onlinetrainticketbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.irctc.onlinetrainticketbooking.dto.User;
import com.irctc.onlinetrainticketbooking.repsonse.ResponseStructure;
import com.irctc.onlinetrainticketbooking.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class UserController {

    @Autowired
    private UserService userService;

    // Insert method for user
    @PostMapping("/saveUser")
    public ResponseStructure<User> insertUser(@RequestBody User user) {
        return userService.insertUser(user);
    }

    // Delete method for user
    @DeleteMapping("/deleteUser/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        return userService.deleteUser(userId);
    }

    // User login with session storage
    @GetMapping("/loginUser/{userName}/{userPassword}")
    public ResponseStructure<User> loginUser(
            @PathVariable String userName,
            @PathVariable String userPassword,
            HttpSession session) {

        ResponseStructure<User> response = userService.loginUser(userName, userPassword);

        if (response.getData() != null) {
            session.setAttribute("loggedInUser", response.getData());  // ✅ Save user in session
        }

        return response;
    }
}
