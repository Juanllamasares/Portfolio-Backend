package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.controller;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juanllamasaresdev.portfolio.profile.application.usecase.CreateProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.application.usecase.DeleteProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.application.usecase.GetProfileListUseCase;
import com.juanllamasaresdev.portfolio.profile.application.usecase.GetProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.application.usecase.UpdateProfileUseCase;
import com.juanllamasaresdev.portfolio.profile.domain.exception.ProfileNotFoundException;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileReqDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileResDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.input.rest.dto.ProfileUpdateDTO;
import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.mapper.ProfileMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
public class ProfileController {
    private final CreateProfileUseCase createProfileUseCase;
    private final GetProfileUseCase getProfileUseCase;
    private final GetProfileListUseCase getProfileListUseCase;
    private final UpdateProfileUseCase updateProfileUseCase;
    private final DeleteProfileUseCase deleteProfileUseCase;

    @GetMapping
    public ResponseEntity<List<ProfileResDTO>> getProfileList() {
        return ResponseEntity.ok(getProfileListUseCase.findAll().stream().map(ProfileMapper::toResDTO).collect(Collectors.toList()));
    }


    @PostMapping
    public ResponseEntity<ProfileResDTO> createProfile(@Valid @RequestBody ProfileReqDTO profileReqDTO) {
        return new ResponseEntity<>(ProfileMapper.toResDTO(createProfileUseCase.createProfile(ProfileMapper.toDomain(profileReqDTO))), HttpStatus.CREATED);
    }

    @GetMapping("/{profileId}")
    public ResponseEntity<ProfileResDTO> getProfile(@PathVariable UUID profileId) {
        var profile = getProfileUseCase.getProfile(profileId)
                .orElseThrow(() -> new ProfileNotFoundException(profileId));
        return ResponseEntity.ok(ProfileMapper.toResDTO(profile));
    }

    @PutMapping("/{profileId}")
    public ResponseEntity<ProfileResDTO> updateProfile(@PathVariable UUID profileId,
            @RequestBody ProfileReqDTO profileReqDTO) {
        return ResponseEntity.ok(ProfileMapper
                .toResDTO(updateProfileUseCase.updateProfile(profileId, ProfileMapper.toDomain(profileReqDTO))));
    }

    @PatchMapping("/{profileId}")
    public ResponseEntity<ProfileResDTO> patchProfile(
            @PathVariable UUID profileId,
            @Valid@RequestBody ProfileUpdateDTO updateDTO) {
        var currentProfile = getProfileUseCase.getProfile(profileId)
                .orElseThrow(() -> new ProfileNotFoundException(profileId));
        var updatedProfile = ProfileMapper.applyUpdate(currentProfile, updateDTO);
        var saved = updateProfileUseCase.updateProfile(profileId, updatedProfile);
        return ResponseEntity.ok(ProfileMapper.toResDTO(saved));
    }

    @DeleteMapping("/{profileId}")
    public ResponseEntity<Void> deleteProfile(@PathVariable UUID profileId) {
        deleteProfileUseCase.deleteProfile(profileId);
        return ResponseEntity.noContent().build();
    }
}
