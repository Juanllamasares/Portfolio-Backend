package com.juanllamasaresdev.portfolio.experience.application.usecase;

import java.util.UUID;

public interface DeleteExperienceUseCase {
    void deleteById(UUID experienceId);
}
