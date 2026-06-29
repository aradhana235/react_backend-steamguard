package com.alphacore.service;

import com.alphacore.repository.CustomerStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class CustomerStatusService {

    @Autowired
    private CustomerStatusRepository repository;

    public List<Object[]> getCustomerStatus(String customerId, String from, String to) {
        String fromDate = (from != null) ? from : LocalDate.now().minusDays(7).toString();
        String toDate = (to != null) ? to : LocalDate.now().toString();

        return repository.getCustomerStatusByDate(
            UUID.fromString(customerId),
            fromDate,
            toDate
        );
    }
}