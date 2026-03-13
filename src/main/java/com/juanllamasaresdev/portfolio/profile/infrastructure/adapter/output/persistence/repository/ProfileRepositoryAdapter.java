package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.output.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.domain.repository.ProfileRepository;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.mapper.ProfileMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ProfileRepositoryAdapter implements ProfileRepository {
    private final ProfileJpaRepository profileJpaRepository;

    @Override
    public Profile save(Profile profile) {
        return ProfileMapper.toDomain(profileJpaRepository.save(ProfileMapper.toEntity(profile)));
    }

    @Override
    public void deleteById(UUID profileId) {
        profileJpaRepository.deleteById(profileId);
    }

    @Override
    public Optional<Profile> findById(UUID profileId) {
        return profileJpaRepository.findById(profileId).map(ProfileMapper::toDomain);
    }

    @Override
    public List<Profile> findAll() {
        return profileJpaRepository.findAll().stream().map(ProfileMapper::toDomain).collect(Collectors.toList());
    }
}
