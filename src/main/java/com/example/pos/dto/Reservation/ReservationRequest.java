package com.example.pos.dto.Reservation;


import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationRequest {

    @NotNull(message = "busId is required")
    @Positive(message = "busId must be positive")
    private Long busId;

    @NotNull(message = "travelDate is required")
    @FutureOrPresent(message = "travelDate cannot be in the past")
    private LocalDate travelDate;

    @NotEmpty(message = "seatNumbers must not be empty")
    private List<@NotNull @Positive Integer> seatNumbers;

    @NotNull(message = "passenger is required")
    @Valid
    private PassengerRequest passenger;
}