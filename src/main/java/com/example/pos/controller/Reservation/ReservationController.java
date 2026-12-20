package com.example.pos.controller.Reservation;

import com.example.pos.dto.Reservation.ReservationRequest;
import com.example.pos.dto.Reservation.ReservationResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.Reservation.IReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReservationController implements IReservationController {

    private IReservationService reservationService;


    @Override
    public ResponseEntity<ApiResponseWrapper<ReservationResponse>> createReservation(ReservationRequest request) {
        return NetworkUtils.wrap(reservationService.createReservation(request));
    }
}
