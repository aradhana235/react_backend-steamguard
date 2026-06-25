package com.alphacore.service;

import com.alphacore.repository.SteamTrapRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SteamTrapService {

    @Autowired
    private SteamTrapRepository steamTrapRepository;

    public List<Object[]> getSteamTrapData() {

        return steamTrapRepository.getSteamTrapData();

    }

}