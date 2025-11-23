package com.example.quanlyxaydung.service.Project;

import com.example.quanlyxaydung.dao.ProjectRepository;
import com.example.quanlyxaydung.entity.Project;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImp implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;


    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public List<Project> searchProjects(String keyword) {
        return projectRepository.findByProjectNameContainingIgnoreCase(keyword);
    }
    @Override
    @Transactional
    public ResponseEntity<?> save(JsonNode json) {
        try {
            Project project = new Project();

            // Nếu có idProject => update
            if (json.has("idProject")) {
                int id = json.get("idProject").asInt();
                Optional<Project> optional = projectRepository.findById(id);
                if (optional.isEmpty()) {
                    return ResponseEntity.badRequest().body("Project không tồn tại");
                }
                project = optional.get();
            }

            // Mapping dữ liệu từ JsonNode sang Project
            if (json.has("projectName"))
                project.setProjectName(json.get("projectName").asText());

            if (json.has("location"))
                project.setLocation(json.get("location").asText());

            if (json.has("startDate")) {
                java.sql.Date start = java.sql.Date.valueOf(json.get("startDate").asText());
                project.setStartDate(start);
            }

            if (json.has("endDate")) {
                java.sql.Date end = java.sql.Date.valueOf(json.get("endDate").asText());
                project.setEndDate(end);
            }

            if (json.has("status"))
                project.setStatus(json.get("status").asBoolean());

            if (json.has("budget"))
                project.setBudget(new BigDecimal(json.get("budget").asText()));

            // Validate ngày
            if (project.getStartDate() != null && project.getEndDate() != null) {
                if (project.getEndDate().before(project.getStartDate())) {
                    return ResponseEntity.badRequest().body("Ngày kết thúc không được trước ngày bắt đầu");
                }
            }

            projectRepository.save(project);

            return ResponseEntity.ok("Lưu project thành công");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Lỗi khi lưu project");
        }
    }
    @Override
    @Transactional
    public ResponseEntity<?> update(JsonNode json) {
        try {
            if (!json.has("idProject")) {
                return ResponseEntity.badRequest().body("idProject bắt buộc phải có để sửa");
            }

            int id = json.get("idProject").asInt();
            Optional<Project> optional = projectRepository.findById(id);
            if (optional.isEmpty()) {
                return ResponseEntity.badRequest().body("Project không tồn tại");
            }

            Project project = optional.get();

            // Mapping dữ liệu từ JsonNode
            if (json.has("projectName"))
                project.setProjectName(json.get("projectName").asText());

            if (json.has("location"))
                project.setLocation(json.get("location").asText());

            if (json.has("startDate")) {
                java.sql.Date start = java.sql.Date.valueOf(json.get("startDate").asText());
                project.setStartDate(start);
            }

            if (json.has("endDate")) {
                java.sql.Date end = java.sql.Date.valueOf(json.get("endDate").asText());
                project.setEndDate(end);
            }

            if (json.has("status"))
                project.setStatus(json.get("status").asBoolean());

            if (json.has("budget"))
                project.setBudget(new BigDecimal(json.get("budget").asText()));

            // Validate ngày
            if (project.getStartDate() != null && project.getEndDate() != null) {
                if (project.getEndDate().before(project.getStartDate())) {
                    return ResponseEntity.badRequest().body("Ngày kết thúc không được trước ngày bắt đầu");
                }
            }

            projectRepository.save(project);
            return ResponseEntity.ok("Cập nhật project thành công");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Lỗi khi cập nhật project");
        }
    }
    @Override
    @Transactional
    public ResponseEntity<?> delete(int idProject) {
        try {
            if (!projectRepository.existsById(idProject)) {
                return ResponseEntity.notFound().build();
            }

            projectRepository.deleteById(idProject);
            return ResponseEntity.ok("Xóa project thành công");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Lỗi khi xóa project");
        }
    }

}
