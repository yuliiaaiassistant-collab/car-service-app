package com.example.carserviceapp.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record RefuelEvent(
        @NotNull @Positive Long odometerKm,
        @NotNull @Positive Double fuelLiters,
        Instant at
) {
}