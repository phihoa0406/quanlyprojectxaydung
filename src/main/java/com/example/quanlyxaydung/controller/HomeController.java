package com.example.quanlyxaydung.controller;

import com.example.quanlyxaydung.service.Project.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private ProjectService projectService;

    // 📌 Lấy danh sách tất cả dự án để hiển thị trên trang home
    @GetMapping("/projects")
    public ResponseEntity<?> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // 📌 Tìm kiếm dự án theo tên (nếu FE muốn thanh search)
    @GetMapping("/projects/search")
    public ResponseEntity<?> searchProjects(@RequestParam String keyword) {
        return ResponseEntity.ok(projectService.searchProjects(keyword));
    }
}
