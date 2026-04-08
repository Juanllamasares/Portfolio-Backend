package com.juanllamasaresdev.portfolio.experience.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;

public interface ExperienceRepository{
    Optional<Experience> findById(UUID experienceId);
    Experience save(Experience experience);
    void deleteById(UUID experienceId);
    List<Experience> findAll();
}
