package com.example.pos.service.Reservation;


import com.example.pos.dto.Reservation.PassengerRequest;
import com.example.pos.dto.Reservation.ReservationRequest;
import com.example.pos.dto.Reservation.ReservationResponse;
import com.example.pos.entity.*;
import com.example.pos.network.ResponseData;
import com.example.pos.repository.Bus.IBusRepository;
import com.example.pos.repository.Reservation.IReservationRepository;
import com.example.pos.repository.IReservedSeatRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

@Service
@Transactional
public class ReservationServiceImpl {

    private static final long HOLD_MINUTES = 10;
    private static final long MIN_MINUTES_BEFORE_DEPARTURE = 10;
    private static final Pattern SL_MOBILE = Pattern.compile("^(?:\\+94|0)7\\d{8}$");

    private final IBusRepository busRepository;
    private final IReservationRepository reservationRepository;
    private final IReservedSeatRepository reservedSeatRepository;


    public ReservationServiceImpl(IBusRepository busRepository, IReservationRepository reservationRepository, IReservedSeatRepository reservedSeatRepository) {
        this.busRepository = busRepository;
        this.reservationRepository = reservationRepository;
        this.reservedSeatRepository = reservedSeatRepository;

    }

    public ResponseData<ReservationResponse> createReservation(ReservationRequest request) {

        List<Integer> seats = request.getSeatNumbers().stream().sorted().toList();
        if (new HashSet<>(seats).size() != seats.size()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST,"Duplicate seat numbers in request"
            );
        }

        PassengerRequest passengerRequest = request.getPassenger();
        String fullName = passengerRequest.getFullName().trim();
        if (fullName.isEmpty()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST,"Full name is required"
            );
        }

        String mobile = passengerRequest.getMobileNumber();
        String email = passengerRequest.getEmail();

        Bus bus = busRepository.findById(request.getBusId()).orElse(null);

        if (!bus.isActive()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Bus is not active"
            );
        }


        BusRoute route = bus.getRoute();
        if (route == null) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Route not found for bus "
            );
        }
        if (!route.isActive()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Route is not active"
            );
        }

        if (bus.getDepartureTime() == null) {
            ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Bus departure time is not configured"
            );
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDate travelDate = request.getTravelDate();

        int totalSeats = bus.getCapacity().getTotalSeats();
        List<Integer> outOfRange = seats.stream().filter(s -> s < 1 || s > totalSeats).toList();
        if (!outOfRange.isEmpty()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Seat numbers not in bus layout"
            );
        }

        List<Integer> unavailable =
                reservedSeatRepository.findUnavailableSeats(bus.getBusId(), travelDate, seats, now);
        if (!unavailable.isEmpty()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST,""
            );
        }

        BigDecimal fare = route.getFarePerSeat();
        Reservation reservation = new Reservation();
        reservation.setBus(bus);
        reservation.setTravelDate(travelDate);
        reservation.setPassengerFullName(fullName);
        reservation.setPassengerMobileNumber(mobile);
        reservation.setPassengerEmail(email);
        reservation.setReservationStatus(ReservationStatus.HELD);
        reservation.setReservedAt(now);
        reservation.setExpiresAt(now.plusMinutes(HOLD_MINUTES));
        reservation.setConfirmedAt(null);
        reservation.setFarePerSeat(fare);
        reservation.setTotalAmount(fare.multiply(BigDecimal.valueOf(seats.size())));
        reservation = reservationRepository.save(reservation);

        Reservation saved = reservation;
        List<ReservedSeat> allocations = seats.stream().map(seatNo -> {
            ReservedSeat rs = new ReservedSeat();
            rs.setReservation(saved);
            rs.setBusId(bus.getBusId());
            rs.setTravelDate(travelDate);
            rs.setSeatNumber(seatNo);
            return rs;
        }).toList();
        reservedSeatRepository.saveAll(allocations);

        ReservationResponse reservationResponse = new ReservationResponse(
                saved.getReservationId(),
                saved.getBus().getBusId(),
                saved.getBus().getRegistrationNumber(),
                saved.getBus().getRoute().getRouteId(),
                saved.getBus().getRoute().getRouteCode(),
                saved.getBus().getRoute().getOrigin(),
                saved.getBus().getRoute().getDestination(),
                saved.getTravelDate(),
                seats,
                saved.getPassengerFullName(),
                saved.getPassengerMobileNumber(),
                saved.getPassengerEmail(),
                saved.getReservationStatus(),
                saved.getReservedAt(),
                saved.getExpiresAt(),
                saved.getConfirmedAt(),
                saved.getFarePerSeat(),
                saved.getTotalAmount()
        );

        return ResponseData.created(
                reservationResponse, "Created Successfully"
        );

















    }


}
