package com.alphacore.repository;

import com.alphacore.model.SteamParameters;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SteamParametersRepository extends JpaRepository<SteamParameters, Long> {
    Optional<SteamParameters> findByCustomerId(UUID customerId);
}