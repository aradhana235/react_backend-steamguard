package com.alphacore.service;

import com.alphacore.model.SteamParameters;
import com.alphacore.repository.SteamParametersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class SteamParametersService {

    @Autowired
    private SteamParametersRepository repository;

    // GET
    public Optional<SteamParameters> getByCustomerId(UUID customerId) {
        return repository.findByCustomerId(customerId);
    }

    // CREATE or UPDATE
    public SteamParameters saveOrUpdate(UUID customerId, SteamParameters params) {
        Optional<SteamParameters> existing = repository.findByCustomerId(customerId);

        if (existing.isPresent()) {
            SteamParameters sp = existing.get();
            sp.setCostPerKg(params.getCostPerKg());
            sp.setVariableCost(params.getVariableCost());
            sp.setPressure(params.getPressure());
            sp.setDiameter(params.getDiameter());
            sp.setUpdatedAt(LocalDateTime.now());
            return repository.save(sp);
        } else {
            params.setCustomerId(customerId);
            params.setCreatedAt(LocalDateTime.now());
            params.setUpdatedAt(LocalDateTime.now());
            return repository.save(params);
        }
    }

    // DELETE
    public void deleteByCustomerId(UUID customerId) {
        repository.findByCustomerId(customerId)
            .ifPresent(repository::delete);
    }
}