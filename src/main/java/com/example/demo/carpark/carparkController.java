package com.example.demo.carpark;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking")
public class carparkController {

    private final carparkService parkingService;

    public carparkController(carparkService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/fee")
    public ParkingResponse calculateFee(@Valid @RequestBody ParkingRequest request) {
        int fee = parkingService.calculateFee(request.vehicleType(), request.minutes());
        return new ParkingResponse(request.vehicleType(), request.minutes(), fee);
    }
}
