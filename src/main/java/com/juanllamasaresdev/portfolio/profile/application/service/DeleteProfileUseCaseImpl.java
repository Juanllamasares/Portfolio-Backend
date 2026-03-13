package com.juanllamasaresdev.portfolio.profile.application.service;

import com.juanllamasaresdev.portfolio.profile.application.usecase.DeleteProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteProfileUseCaseImpl implements DeleteProfileUseCase {

    private final ProfileRepository profileRepository;

    @Override
    public void deleteProfile(UUID profileId) {
        profileRepository.deleteById(profileId);
    }
}
