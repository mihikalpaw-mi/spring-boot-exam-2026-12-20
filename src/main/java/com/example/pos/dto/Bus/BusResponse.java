package com.example.pos.dto.Bus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusResponse {

    Long busId;
    String registrationNumber;
    Long routeId;
    String routeCode;
    LocalTime departureTime;
    boolean active;
    Long capacityId;
    String capacityName;
    Integer totalSeatCount;
//    List<Integer> standardSeatNumbers;
}
