package com.alphacore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alphacore.repository.ProfitLossRepository;

@Service
public class ProfitLossService {

    @Autowired
    private ProfitLossRepository profitLossRepository;

    public List<Object[]> getProfitLoss(

            String customerId,

            String period

    ) {

        Long fromTs;

        long now = System.currentTimeMillis();

        switch (period) {

            case "week":

                fromTs =
                        now - 7L * 24 * 60 * 60 * 1000;

                break;

            case "month":

                fromTs =
                        now - 30L * 24 * 60 * 60 * 1000;

                break;

            case "year":

                fromTs =
                        now - 365L * 24 * 60 * 60 * 1000;

                break;

            default:

                fromTs = 0L;

        }

        return profitLossRepository
                .getProfitLoss(
                        customerId,
                        fromTs
                );

    }

}