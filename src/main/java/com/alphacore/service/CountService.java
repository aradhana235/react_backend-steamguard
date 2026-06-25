package com.alphacore.service;

import com.alphacore.repository.CountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CountService {

    @Autowired
    private CountRepository countRepository;

    public List<Map<String, Object>> getCustomerSummary() {
        return countRepository.getCustomerSummary();
    }
}