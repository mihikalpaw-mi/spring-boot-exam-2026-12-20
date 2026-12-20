package com.example.pos.controller.Reservation;


import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.dto.Reservation.ReservationRequest;
import com.example.pos.dto.Reservation.ReservationResponse;
import com.example.pos.network.ApiResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + "/reservation")
public interface IReservationController {

    @PostMapping
    ResponseEntity<ApiResponseWrapper<ReservationResponse>> createReservation(@Valid @RequestBody ReservationRequest request) ;
}
