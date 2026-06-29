package com.alphacore.controller;

import com.alphacore.model.SteamParameters;
import com.alphacore.service.SteamParametersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/steam-parameters")
@CrossOrigin("*")
public class SteamParametersController {

    @Autowired
    private SteamParametersService steamService;

    // GET
    @GetMapping("/{customerId}")
    public ResponseEntity<?> getSteamParameters(@PathVariable UUID customerId) {

        Optional<SteamParameters> data = steamService.getByCustomerId(customerId);

        if (data.isPresent()) {
            return ResponseEntity.ok(data.get());
        }

        return ResponseEntity.notFound().build();
    }

    // CREATE / UPDATE
    @PostMapping("/{customerId}")
    public ResponseEntity<SteamParameters> saveSteamParameters(
            @PathVariable UUID customerId,
            @RequestBody SteamParameters params) {

        return ResponseEntity.ok(
                steamService.saveOrUpdate(customerId, params)
        );
    }

    // DELETE
    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> deleteSteamParameters(
            @PathVariable UUID customerId) {

        steamService.deleteByCustomerId(customerId);

        return ResponseEntity.ok("Deleted Successfully");
    }
}