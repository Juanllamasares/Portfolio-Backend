package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.mapper;

import com.juanllamasaresdev.portfolio.profile.domain.model.Profile;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileReqDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileResDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileUpdateDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.output.persistence.entity.ProfileEntity;

public class ProfileMapper {

    private ProfileMapper() {
    }

    // Persistencia <-> Dominio
    public static ProfileEntity toEntity(Profile profile) {
        return ProfileEntity.builder()
                .profileId(profile.profileId())
                .fullName(profile.fullName())
                .profession(profile.profession())
                .phone(profile.phone())
                .email(profile.email())
                .photoUrl(profile.photoUrl())
                .linkedinUrl(profile.linkedinUrl())
                .githubUrl(profile.githubUrl())
                .summary(profile.summary())
                .build();
    }

    public static Profile toDomain(ProfileEntity entity) {
        return Profile.builder()
                .profileId(entity.getProfileId())
                .fullName(entity.getFullName())
                .profession(entity.getProfession())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .photoUrl(entity.getPhotoUrl())
                .linkedinUrl(entity.getLinkedinUrl())
                .githubUrl(entity.getGithubUrl())
                .summary(entity.getSummary())
                .build();
    }

    // REST -> Dominio
    public static Profile toDomain(ProfileReqDTO dto) {
        return Profile.builder()
                .profileId(null)
                .fullName(dto.fullName())
                .profession(dto.profession())
                .phone(dto.phone())
                .email(dto.email())
                .photoUrl(dto.photoUrl())
                .linkedinUrl(dto.linkedinUrl())
                .githubUrl(dto.githubUrl())
                .summary(dto.summary())
                .build();
    }

    // Dominio -> REST
    public static ProfileResDTO toResDTO(Profile profile) {
        return ProfileResDTO.builder()
                .profileId(profile.profileId())
                .fullName(profile.fullName())
                .profession(profile.profession())
                .phone(profile.phone())
                .email(profile.email())
                .photoUrl(profile.photoUrl())
                .linkedinUrl(profile.linkedinUrl())
                .githubUrl(profile.githubUrl())
                .summary(profile.summary())
                .build();
    }

    // Dominio + UpdateDTO -> Dominio (para PUT/PATCH)
    public static Profile applyUpdate(Profile profile, ProfileUpdateDTO dto) {
        return Profile.builder()
                .profileId(profile.profileId())
                .fullName(dto.fullName() != null ? dto.fullName() : profile.fullName())
                .profession(dto.profession() != null ? dto.profession() : profile.profession())
                .phone(dto.phone() != null ? dto.phone() : profile.phone())
                .email(dto.email() != null ? dto.email() : profile.email())
                .photoUrl(dto.photoUrl() != null ? dto.photoUrl() : profile.photoUrl())
                .linkedinUrl(dto.linkedinUrl() != null ? dto.linkedinUrl() : profile.linkedinUrl())
                .githubUrl(dto.githubUrl() != null ? dto.githubUrl() : profile.githubUrl())
                .summary(dto.summary() != null ? dto.summary() : profile.summary())
                .build();
    }
}
