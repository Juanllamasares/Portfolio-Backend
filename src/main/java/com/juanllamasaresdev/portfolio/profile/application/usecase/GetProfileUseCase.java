package com.juanllamasaresdev.portfolio.profile.application.usecase;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;

import java.util.Optional;
import java.util.UUID;

public interface GetProfileUseCase {
    Optional<Profile> getProfile(UUID profileId);
}
