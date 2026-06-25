package com.alphacore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.alphacore.service.ProfitLossService;
@RestController
@RequestMapping("/api/profit-loss")
@CrossOrigin("*")
public class ProfitLossController {

    @Autowired
    private ProfitLossService profitLossService;

    @GetMapping
    public List<Object[]> getProfitLoss(

            @RequestParam(required = false)
            String customerId,

            @RequestParam(
                    defaultValue = "week"
            )
            String period

    ) {

        return profitLossService
                .getProfitLoss(
                        customerId,
                        period
                );

    }

}