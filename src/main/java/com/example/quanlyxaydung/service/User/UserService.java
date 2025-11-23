package com.example.quanlyxaydung.service.User;

import com.example.quanlyxaydung.entity.User;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;
public interface UserService {
    public ResponseEntity<?> register(User user);
    public ResponseEntity<?> save(JsonNode userJson, String option);
    public ResponseEntity<?> delete(long id);
    public User getUserById(int id);
    public User checkLogin(String username, String password);

}
