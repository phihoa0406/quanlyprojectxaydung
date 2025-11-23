package com.example.quanlyxaydung.controller;

import com.example.quanlyxaydung.entity.User;
import com.example.quanlyxaydung.security.LoginRequest;
import com.example.quanlyxaydung.service.User.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        User user = userService.checkLogin(
                request.getUsername(),
                request.getPassword()
        );

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body("Sai username hoặc password");
        }

        // Nếu cần trả thêm user info thì cho vào đây
        return ResponseEntity.ok("LOGIN_SUCCESS");
    }
}