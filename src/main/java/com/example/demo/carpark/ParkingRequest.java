package com.example.demo.carpark;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ParkingRequest(
        @NotNull(message = "vehicleType là bắt buộc")
        VehicleType vehicleType,

        @NotNull(message = "thời gian gửi không được để trống")
        @Min(value = 1, message = "thời gian gửi phải từ 1 phút trở lên")
        Integer minutes) {
}
