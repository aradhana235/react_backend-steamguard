package com.alphacore.repository;

import com.alphacore.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DeviceRepository extends JpaRepository<Device, UUID> {

    long count();

    // Customer wise devices
    List<Device> findByCustomerId(UUID customerId);

    // Customer wise count
    long countByCustomerId(UUID customerId);
}