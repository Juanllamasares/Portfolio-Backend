package com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.output.persistence.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juanllamasaresdev.portfolio.profile.infrastructure.adapter.output.persistence.entity.ProfileEntity;

public interface ProfileJpaRepository extends JpaRepository<ProfileEntity, UUID>{
    
}
