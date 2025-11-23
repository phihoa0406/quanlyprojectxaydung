package com.example.quanlyxaydung.controller;


import com.example.quanlyxaydung.entity.User;
import com.example.quanlyxaydung.service.User.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 📌 Lấy thông tin người dùng theo id
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    // 📌 Kiểm tra login (có thể dùng cho FE gọi để xác thực session)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password) {
        User user = userService.checkLogin(username, password);
        if (user == null) {
            return ResponseEntity.status(401).body("Sai username hoặc password");
        }
        return ResponseEntity.ok(user); // trả về thông tin user nếu login thành công
    }
}