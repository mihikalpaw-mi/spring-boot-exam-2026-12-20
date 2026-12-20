package com.example.pos.dto.Bus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusRequest {
    @NotBlank
    @Size(max=30) String registrationNumber;
    @NotNull
    @Positive Long routeId;
    @NotNull @Positive Long capacityId;
    @NotNull String departureTime;
    @NotNull Boolean active;
}
