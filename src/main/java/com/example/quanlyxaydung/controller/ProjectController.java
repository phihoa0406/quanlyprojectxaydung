package com.example.quanlyxaydung.controller;

import com.example.quanlyxaydung.service.Project.ProjectService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // 📌 Thêm mới project
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody JsonNode json) {
        return projectService.save(json);
    }

    // 📌 Sửa project
    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody JsonNode json) {
        return projectService.update(json);
    }

    // 📌 Xoá project
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        return projectService.delete(id);
    }
}