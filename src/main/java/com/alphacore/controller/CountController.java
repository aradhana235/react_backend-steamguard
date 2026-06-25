package com.alphacore.controller;

import com.alphacore.service.CountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/count")
@CrossOrigin("*")
public class CountController {

    @Autowired
    private CountService CountService;

    @GetMapping("/customer-summary")
    public ResponseEntity<List<Map<String, Object>>> getCustomerSummary() {
        return ResponseEntity.ok(CountService.getCustomerSummary());
    }
}