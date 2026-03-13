package com.juanllamasaresdev.portfolio.profile.application.service;

import com.juanllamasaresdev.portfolio.profile.application.usecase.GetProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.exception.ProfileNotFoundException;
import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetProfileUseCaseImpl implements GetProfileUseCase {

    private  final ProfileRepository profileRepository;

    @Override
    public Optional<Profile> getProfile(UUID profileId) {
        return Optional.ofNullable(profileRepository.findById(profileId).orElseThrow(() -> new ProfileNotFoundException(profileId)));
    }
}
