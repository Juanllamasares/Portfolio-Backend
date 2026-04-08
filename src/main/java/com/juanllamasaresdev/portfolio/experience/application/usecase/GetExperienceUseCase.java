package com.juanllamasaresdev.portfolio.experience.application.usecase;

import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;

import java.util.Optional;
import java.util.UUID;

public interface GetExperienceUseCase {
    Optional<Experience> findById(UUID experienceId);
}
