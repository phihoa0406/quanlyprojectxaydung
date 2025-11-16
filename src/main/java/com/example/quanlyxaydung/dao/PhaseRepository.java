package com.example.quanlyxaydung.dao;

import com.example.quanlyxaydung.entity.Phase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "phases")
public interface PhaseRepository extends JpaRepository<Phase, Integer> {
}
