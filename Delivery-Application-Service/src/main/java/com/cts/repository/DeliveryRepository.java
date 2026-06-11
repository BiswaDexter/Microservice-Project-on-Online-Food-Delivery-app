package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

}
