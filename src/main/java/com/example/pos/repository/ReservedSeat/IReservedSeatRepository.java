package com.example.pos.repository;

import com.example.pos.entity.ReservedSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface IReservedSeatRepository extends JpaRepository<ReservedSeat, Long> {


    @Query("""
            select distinct rs.seatNumber
            from ReservedSeat rs
            join rs.reservation r
            where rs.busId = :busId
              and rs.travelDate = :travelDate
              and rs.seatNumber in :seatNumbers
              and (
                    r.reservationStatus = com.example.pos.entity.ReservationStatus.CONFIRMED
                 or (r.reservationStatus = com.example.pos.entity.ReservationStatus.HELD
                     and r.expiresAt > :now)
              )
            order by rs.seatNumber
            """)
    List<Integer> findUnavailableSeats(@Param("busId") Long busId,
                                       @Param("travelDate") LocalDate travelDate,
                                       @Param("seatNumbers") Collection<Integer> seatNumbers,
                                       @Param("now") LocalDateTime now);
}