package com.alphacore.service;

import com.alphacore.model.ProfitLossDaily;
import com.alphacore.model.SteamParameters;
import com.alphacore.repository.ProfitLossDailyRepository;
import com.alphacore.repository.SteamParametersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProfitLossDailyService {

    @Autowired
    private ProfitLossDailyRepository profitLossRepo;

    @Autowired
    private SteamParametersRepository steamParamsRepo;

    // GET by period
    public List<ProfitLossDaily> getByPeriod(UUID customerId, String period) {
        LocalDate from;

        switch (period) {
            case "week":
                from = LocalDate.now().minusDays(7);
                break;
            case "month":
                from = LocalDate.now().withDayOfMonth(1);
                break;
            case "year":
                from = LocalDate.now().withDayOfYear(1);
                break;
            default:
                from = LocalDate.now().minusDays(7);
        }

        return profitLossRepo.findByCustomerIdAndDateRange(customerId, from);
    }

    // GET by custom date range
    public List<ProfitLossDaily> getByDateRange(UUID customerId, LocalDate from, LocalDate to) {
        return profitLossRepo.findByCustomerIdBetweenDates(customerId, from, to);
    }

    // CALCULATE and SAVE — formula based
    public ProfitLossDaily calculateAndSave(
        UUID customerId,
        UUID deviceId,
        String deviceName,
        LocalDate logDate,
        String trapStatus
    ) {
        Optional<SteamParameters> paramsOpt = steamParamsRepo.findByCustomerId(customerId);

        double costPerKg = 0;
        double pressure = 0;
        double diameter = 0;

        if (paramsOpt.isPresent()) {
            SteamParameters sp = paramsOpt.get();
            costPerKg = sp.getCostPerKg();
            pressure = sp.getPressure();
            diameter = sp.getDiameter();
        }

        // Steam Loss Formula: C × d² × P
        double steamLossKgHr = 0.0012 * Math.pow(diameter, 2) * pressure;
        double steamLossKgDay = 0;
        double costImpact = 0;
        double steamSavedKg = 0;
        double costSaved = 0;

        if (trapStatus.equalsIgnoreCase("blocked") ||
            trapStatus.equalsIgnoreCase("full leak") ||
            trapStatus.equalsIgnoreCase("partial leak")) {

            steamLossKgDay = steamLossKgHr * 24;
            costImpact = steamLossKgDay * costPerKg;

        } else if (trapStatus.equalsIgnoreCase("normal")) {
            steamSavedKg = steamLossKgHr * 24;
            costSaved = steamSavedKg * costPerKg;
        }

        ProfitLossDaily pld = new ProfitLossDaily();
        pld.setCustomerId(customerId);
        pld.setDeviceId(deviceId);
        pld.setDeviceName(deviceName);
        pld.setLogDate(logDate);
        pld.setSteamLossKg(steamLossKgDay);
        pld.setCostImpact(costImpact);
        pld.setSteamSavedKg(steamSavedKg);
        pld.setCostSaved(costSaved);

        return profitLossRepo.save(pld);
    }
}