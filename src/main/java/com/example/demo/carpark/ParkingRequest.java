package com.example.demo.carpark;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ParkingRequest(
        @NotNull(message = "vehicleType là bắt buộc")
        VehicleType vehicleType,

        @NotNull(message = "minutes là bắt buộc")
        @Min(value = 1, message = "minutes phải từ 1 trở lên")
        Integer minutes) {
}
