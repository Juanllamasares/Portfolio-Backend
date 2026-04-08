package com.juanllamasaresdev.portfolio.experience.application.service;

import com.juanllamasaresdev.portfolio.experience.application.usecase.DeleteExperienceUseCase;
import com.juanllamasaresdev.portfolio.experience.domain.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteExperienceUseCaseImpl implements DeleteExperienceUseCase {

    private final ExperienceRepository experienceRepository;

    @Override
    public void deleteById(UUID experienceId) {
        experienceRepository.deleteById(experienceId);
    }
}
