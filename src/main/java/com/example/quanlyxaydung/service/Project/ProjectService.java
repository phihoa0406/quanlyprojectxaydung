package com.example.quanlyxaydung.service.Project;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;

public interface ProjectService {
    public ResponseEntity<?> save(JsonNode JsonNode);
    public ResponseEntity<?> update(JsonNode JsonNode);
    public ResponseEntity<?> delete(int idProject);
}
