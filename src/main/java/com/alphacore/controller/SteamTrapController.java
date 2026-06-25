package com.alphacore.controller;

import com.alphacore.service.SteamTrapService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api")

@CrossOrigin("*")

public class SteamTrapController {

    @Autowired

    private SteamTrapService steamTrapService;


    @GetMapping("/steamtrap")

    public ResponseEntity<?> getSteamTrapData() {

        return ResponseEntity.ok(

                steamTrapService.getSteamTrapData()

        );

    }

}