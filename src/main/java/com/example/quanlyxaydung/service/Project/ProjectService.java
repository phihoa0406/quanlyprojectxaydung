package com.example.quanlyxaydung.service.Project;

import com.example.quanlyxaydung.entity.Project;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProjectService {
    public ResponseEntity<?> save(JsonNode JsonNode);
    public ResponseEntity<?> update(JsonNode JsonNode);
    public ResponseEntity<?> delete(int idProject);
    // Lấy tất cả dự án (dành cho trang home)
    List<Project> getAllProjects();

    // Tìm kiếm dự án theo tên
    List<Project> searchProjects(String keyword);
}
