package com.juanllamasaresdev.portfolio.profile.application.service;

import com.juanllamasaresdev.portfolio.profile.application.usecase.UpdateProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.exception.ProfileNotFoundException;
import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateProfileUseCaseImpl implements UpdateProfileUseCase {

    private final ProfileRepository profileRepository;

    @Override
    public Profile updateProfile(UUID profileId, Profile profile) {
        profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileNotFoundException(profileId));

        Profile profileUpdated = Profile.builder()
                .profileId(profileId)
                .fullName(profile.fullName())
                .photoUrl(profile.photoUrl())
                .profession(profile.profession())
                .phone(profile.phone())
                .email(profile.email())
                .linkedinUrl(profile.linkedinUrl())
                .githubUrl(profile.githubUrl())
                .summary(profile.summary())
                .build();

        return profileRepository.save(profileUpdated);
    }
}
