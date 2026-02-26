package com.oceanview.resort.factory;

import org.springframework.stereotype.Component;

@Component
public class RoomFactory {

    public double getRoomRate(String roomType) {
        switch (roomType.toLowerCase()) {
            case "standard": return 8000;
            case "deluxe": return 12000;
            case "suite": return 20000;
            default: throw new IllegalArgumentException("Invalid Room Type");
        }
    }
}