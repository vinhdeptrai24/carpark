package com.example.demo.carpark;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class carparkService {

    private static final int FREE_MINUTES = 15;
    private static final int MAX_MINUTES = 7 * 24 * 60;

    public int calculateFee(VehicleType vehicleType, int minutes) {
        if (minutes > MAX_MINUTES) {
            throw new apiException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "PARKING_TOO_LONG", "Không được gửi xe quá 7 ngày");
        }
        if (minutes <= FREE_MINUTES) {
            return 0;
        }
        int hours = (minutes + 59) / 60;

        return switch (vehicleType) {
            case MOTORBIKE -> hours * 3_000;
            case CAR -> 20_000 + (hours - 1) * 10_000;
        };
    }
}
