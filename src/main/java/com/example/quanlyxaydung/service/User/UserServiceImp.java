package com.example.quanlyxaydung.service.User;

import com.example.quanlyxaydung.dao.RoleRepository;
import com.example.quanlyxaydung.dao.UserRepository;
import com.example.quanlyxaydung.entity.Role;
import com.example.quanlyxaydung.entity.User;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImp implements UserService{

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    private final ObjectMapper objectMapper;

    public UserServiceImp(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public User checkLogin(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) return null;

        // Plain text login (theo yêu cầu)
        if (user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }


    public ResponseEntity<?> register(User user){
        // Kiểm tra username đã tồn tại chưa
        if (userRepository.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Username đã tồn tại.");
        }
        // Cho role mặc định
        List<Role> roleList = new ArrayList<>();
        roleList.add(roleRepository.findByNameRole("CUSTOMER"));
        user.setListRoles(roleList);
        // Lưu vào database
        userRepository.save(user);
        return ResponseEntity.ok("Đăng ký thành công!");
    }

    @Override
    public ResponseEntity<?> save(JsonNode userJson, String option)
    {
        try {
            User user = objectMapper.treeToValue(userJson, User.class);
            // Kiểm tra username đã tồn tại chưa
            if (!option.equals("update")) {
                // kiem tra username
                if (userRepository.existsByUsername(user.getUsername())) {
                    return ResponseEntity.badRequest().body("Username đã tồn tại.");
                }
            }
            // Set role cho user
            int idRoleRequest = Integer.parseInt(String.valueOf(userJson.get("role")));
            Optional<Role> role = roleRepository.findById(idRoleRequest);
            List<Role> roles = new ArrayList<>();
            roles.add(role.get());
            user.setListRoles(roles);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok("thành công");
    }

    @Override
    public ResponseEntity<?> delete(long id) {
        try {
            if (!userRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }

            userRepository.deleteById(id);
            return ResponseEntity.ok("thành công");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }

    }

    @Override
    public User getUserById(int id) {
        return userRepository.findUserById(id);
    }

    private String generateActivationCode() {
        return UUID.randomUUID().toString();
    }


}
