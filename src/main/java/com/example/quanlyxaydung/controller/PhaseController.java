package com.example.quanlyxaydung.controller;

import com.example.quanlyxaydung.entity.Phase;
import com.example.quanlyxaydung.service.phase.PhaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/phase")
public class PhaseController {

    @Autowired
    private PhaseService phaseService;

    // 📌 Lấy tất cả tiến độ
    @GetMapping("/all")
    public ResponseEntity<List<Phase>> getAllPhases() {
        return ResponseEntity.ok(phaseService.getAllPhases());
    }

    // 📌 Lấy tiến độ theo id
    @GetMapping("/{id}")
    public ResponseEntity<Phase> getPhaseById(@PathVariable int id) {
        return ResponseEntity.ok(phaseService.getPhaseById(id));
    }

    // 📌 Tạo mới tiến độ
    @PostMapping("/create")
    public ResponseEntity<Phase> createPhase(@RequestBody Phase phase) {
        return ResponseEntity.ok(phaseService.savePhase(phase));
    }

    // 📌 Cập nhật tiến độ theo ID
    @PutMapping("/update/{id}")
    public ResponseEntity<Phase> updatePhase(
            @PathVariable int id,
            @RequestBody Phase phase
    ) {
        return ResponseEntity.ok(phaseService.updatePhase(id, phase));
    }

    // 📌 Xoá tiến độ
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePhase(@PathVariable int id) {
        phaseService.deletePhase(id);
        return ResponseEntity.ok("Đã xoá thành công tiến độ có id = " + id);
    }
}