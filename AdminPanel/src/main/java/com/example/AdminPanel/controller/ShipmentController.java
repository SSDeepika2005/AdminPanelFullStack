package com.example.AdminPanel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.AdminPanel.model.Shipment;
import com.example.AdminPanel.model.ShipmentStatus;
import com.example.AdminPanel.service.ShipmentService;

@RestController
public class ShipmentController {

	
	@Autowired 
	ShipmentService shipmentService;   
	 @PostMapping
	    public Shipment createShipment(@RequestBody Shipment shipment) {
	        return shipmentService.createShipment(shipment);
	    }

	    // Update shipment status
	    @PutMapping("/{id}/status")
	    public Shipment updateShipmentStatus(@PathVariable Long id, @RequestParam ShipmentStatus status) {
	        return shipmentService.updateShipmentStatus(id, status);
	    }

	    // Get all shipments
	    @GetMapping
	    public List<Shipment> getAllShipments() {
	        return shipmentService.getAllShipments();
	    }
	    
	    @GetMapping("/status/{status}")
	    public List<Shipment> getShipmentsByStatus(@PathVariable ShipmentStatus status) {
	        return shipmentService.getShipmentsByStatus(status);
	    }
}
