package com.example.quanlyxaydung.dao;

import com.example.quanlyxaydung.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "projects")
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    // Tìm kiếm dự án theo tên (không phân biệt hoa thường)
    List<Project> findByProjectNameContainingIgnoreCase(String projectName);
}
