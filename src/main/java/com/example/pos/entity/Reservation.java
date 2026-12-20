package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long reservationId ;


    @ManyToOne(optional=false,fetch=FetchType.LAZY)
    @JoinColumn(name="bus_id",nullable=false)
    private Bus bus;

    @Column(name="travel_date",nullable=false)
    private LocalDate travelDate;

    @Column(name="passenger_full_name",nullable=false,length=120)
    private String passengerFullName;

    @Column(name="passenger_mobile_number",nullable=false,length=15)
    private String passengerMobileNumber;

    @Column(name="passenger_email",length=150)
    private String passengerEmail;

    @Column(name = "reservation_status")
    @Enumerated(EnumType.STRING)
    private ReservationStatus reservationStatus;

    @Column( name = "reserved_at")
    private LocalDateTime reserved_at ;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt ;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt ;

    @Column(name="fare_per_seat",nullable=false,precision=10,scale=2)
    private BigDecimal farePerSeat;

    @Column(name="total_amount",nullable=false,precision=10,scale=2)
    private BigDecimal totalAmount;


}
