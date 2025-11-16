package com.example.quanlyxaydung.service.phase;

import com.example.quanlyxaydung.entity.Phase;

import java.util.List;

public interface PhaseService {
    Phase savePhase(Phase phase);       // thêm mới hoặc cập nhật
    Phase updatePhase(int id, Phase phase); // sửa
    void deletePhase(int id);           // xóa
    List<Phase> getAllPhases();         // lấy danh sách
    Phase getPhaseById(int id);         // lấy 1 phase theo id
}
