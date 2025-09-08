package com.example.AdminPanel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.Shipment;
import com.example.AdminPanel.model.ShipmentStatus;

public interface ShipmentRepo extends JpaRepository<Shipment,Long>{

	List<Shipment> findByStatus(ShipmentStatus status);

}
