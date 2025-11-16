package com.example.quanlyxaydung.service.phase;


import com.example.quanlyxaydung.dao.PhaseRepository;
import com.example.quanlyxaydung.entity.Phase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PhaseServiceImpl implements PhaseService {

    @Autowired
    private PhaseRepository phaseRepository;

    @Override
    public Phase savePhase(Phase phase) {
        return phaseRepository.save(phase);
    }

    @Override
    public Phase updatePhase(int id, Phase phase) {
        Optional<Phase> optionalPhase = phaseRepository.findById(id);
        if (optionalPhase.isPresent()) {
            Phase existingPhase = optionalPhase.get();
            existingPhase.setPhaseName(phase.getPhaseName());
            existingPhase.setStartDate(phase.getStartDate());
            existingPhase.setEndDate(phase.getEndDate());
            existingPhase.setStatus(phase.getStatus());
            return phaseRepository.save(existingPhase);
        } else {
            throw new RuntimeException("Phase với id " + id + " không tồn tại");
        }
    }

    @Override
    public void deletePhase(int id) {
        if (phaseRepository.existsById(id)) {
            phaseRepository.deleteById(id);
        } else {
            throw new RuntimeException("Phase với id " + id + " không tồn tại");
        }
    }

    @Override
    public List<Phase> getAllPhases() {
        return phaseRepository.findAll();
    }

    @Override
    public Phase getPhaseById(int id) {
        return phaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Phase với id " + id + " không tồn tại"));
    }
}
