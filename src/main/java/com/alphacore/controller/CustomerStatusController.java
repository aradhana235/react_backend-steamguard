package com.alphacore.controller;

import com.alphacore.service.CustomerStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-status")
@CrossOrigin(origins = "*")
public class CustomerStatusController {

    @Autowired
    private CustomerStatusService service;
    @GetMapping
    public ResponseEntity<List<Object[]>> getCustomerStatus(
        @RequestParam String customerId,
        @RequestParam(required = false) String from,
        @RequestParam(required = false) String to
    ) {
        return ResponseEntity.ok(service.getCustomerStatus(customerId, from, to));
    }
}