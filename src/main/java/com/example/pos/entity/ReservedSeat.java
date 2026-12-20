package com.example.pos.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reserved_seat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservedSeat {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false,fetch=FetchType.LAZY)
    @JoinColumn(name="reservation_id",nullable=false)
    private Reservation reservation;

    @Column(name="bus_id",nullable=false)
    private Long busId;

    @Column(name="travel_date",nullable=false)
    private LocalDate travelDate;

    @Column(name="seat_number",nullable=false)
    private Integer seatNumber;


}
