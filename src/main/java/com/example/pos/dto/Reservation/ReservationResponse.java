package com.example.pos.dto.Reservation;

import com.example.pos.entity.ReservationStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {

    private Long reservationId;


    private Long busId;
    private String registrationNumber;
    private Long routeId;
    private String routeCode;
    private String origin;
    private String destination;

    private LocalDate travelDate;
    private List<Integer> seatNumbers;


    private String passengerFullName;
    private String passengerMobileNumber;
    private String passengerEmail;

    private ReservationStatus status;
    private LocalDateTime reservedAt;
    private LocalDateTime expiresAt;
    private LocalDateTime confirmedAt;

    private BigDecimal farePerSeat;
    private BigDecimal totalAmount;
}