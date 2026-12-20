package com.example.pos.dto.BusRoute;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
public class BusRouteRequest {
        @NotBlank @Size(max=20) String routeCode;
        @NotBlank @Size(max=100) String origin;
        @NotBlank @Size(max=100) String destination;
        @NotNull @DecimalMin("0.01")
        @Digits(integer=8,fraction=2) BigDecimal farePerSeat;
        @NotNull Boolean active;
}
