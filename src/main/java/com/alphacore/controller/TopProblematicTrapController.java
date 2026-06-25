
package com.alphacore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alphacore.service.TopProblematicTrapService;

@RestController
@RequestMapping("/api/dashboard")
public class TopProblematicTrapController {

    @Autowired
    private TopProblematicTrapService topProblematicTrapService;

    @GetMapping("/problematic-traps/{customerId}")
    public ResponseEntity<List<Object[]>> getTopProblematicTraps(
            @PathVariable String customerId) {

        return ResponseEntity.ok(
                topProblematicTrapService.getTopProblematicTraps(customerId)
        );
    }
}