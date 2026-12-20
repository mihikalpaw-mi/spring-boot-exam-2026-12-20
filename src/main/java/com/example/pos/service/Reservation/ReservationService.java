package com.example.pos.service.Reservation;


import com.example.pos.dto.Reservation.ReservationRequest;
import com.example.pos.dto.Reservation.ReservationResponse;
import com.example.pos.network.ResponseData;
import org.springframework.stereotype.Service;

@Service
public class ReservationService implements IReservationService {
    @Override
    public ResponseData<ReservationResponse> createReservation(ReservationRequest request) {
        return null;
    }
}
