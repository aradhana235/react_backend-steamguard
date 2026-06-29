package com.alphacore.controller;

import com.alphacore.model.ProfitLossDaily;
import com.alphacore.service.ProfitLossDailyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/profit-loss")
@CrossOrigin("*")
public class ProfitLossDailyController {

    @Autowired
    private ProfitLossDailyService profitLossDailyService;

    // WEEK / MONTH / YEAR
    @GetMapping("/{customerId}")
    public ResponseEntity<List<ProfitLossDaily>> getProfitLoss(
            @PathVariable UUID customerId,
            @RequestParam(defaultValue = "week") String period) {

        List<ProfitLossDaily> result =
                profitLossDailyService.getByPeriod(customerId, period);

        return ResponseEntity.ok(result);
    }

    // CUSTOM DATE RANGE
    @GetMapping("/{customerId}/range")
    public ResponseEntity<List<ProfitLossDaily>> getProfitLossByRange(
            @PathVariable UUID customerId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to) {

        List<ProfitLossDaily> result =
                profitLossDailyService.getByDateRange(customerId, from, to);

        return ResponseEntity.ok(result);
    }

    // CALCULATE & SAVE
    @PostMapping("/calculate")
    public ResponseEntity<ProfitLossDaily> calculate(
            @RequestParam UUID customerId,
            @RequestParam UUID deviceId,
            @RequestParam String deviceName,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate logDate,

            @RequestParam String trapStatus) {

        ProfitLossDaily result =
                profitLossDailyService.calculateAndSave(
                        customerId,
                        deviceId,
                        deviceName,
                        logDate,
                        trapStatus
                );

        return ResponseEntity.ok(result);
    }
}