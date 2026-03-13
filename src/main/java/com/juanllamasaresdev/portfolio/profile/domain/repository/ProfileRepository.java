package com.juanllamasaresdev.portfolio.profile.domain.repository;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository {
    Profile save(Profile profile);
    void deleteById(UUID profileId);
    Optional<Profile> findById(UUID profileId);
    List<Profile> findAll();
}
