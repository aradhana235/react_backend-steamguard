package com.alphacore.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alphacore.repository.TopProblematicTrapRepository;

@Service
public class TopProblematicTrapService {

    @Autowired
    private TopProblematicTrapRepository topProblematicTrapRepository;

    public List<Object[]> getTopProblematicTraps(String customerId) {

        return topProblematicTrapRepository.getTopProblematicTraps(
                UUID.fromString(customerId)
        );
    }
}