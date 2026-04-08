package com.juanllamasaresdev.portfolio.experience.application.service;

import com.juanllamasaresdev.portfolio.experience.application.usecase.UpdateExperienceUseCase;
import com.juanllamasaresdev.portfolio.experience.domain.exception.ExperienceNotFoundException;
import com.juanllamasaresdev.portfolio.experience.domain.model.Experience;
import com.juanllamasaresdev.portfolio.experience.domain.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateExperienceUseCaseImpl implements UpdateExperienceUseCase {

    private final ExperienceRepository experienceRepository;


    @Override
    public Experience updateExperience(UUID experienceId, Experience experience) {
        experienceRepository.findById(experienceId).orElseThrow(()->new ExperienceNotFoundException("Experience not found with id: " + experienceId));

        Experience experienceUpdated = Experience.builder()
                .experienceId(experienceId)
                .company(experience.company())
                .position(experience.position())
                .description(experience.description())
                .startDate(experience.startDate())
                .endDate(experience.endDate())
                .build();

        return experienceRepository.save(experienceUpdated);
    }
}
