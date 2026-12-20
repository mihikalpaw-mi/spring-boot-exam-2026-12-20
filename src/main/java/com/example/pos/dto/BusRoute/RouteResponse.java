package com.example.pos.dto.BusRoute;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteResponse {
    Long routeId;
    String routeCode;
    String origin;
    String destination;
    BigDecimal farePerSeat;
    boolean active;
}
