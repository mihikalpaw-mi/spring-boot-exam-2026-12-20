package com.example.pos.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "bus")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column( name = "bus_id")
    private Long busId ;

    @Column( name = "registration_number" , nullable = false , unique = true)
    private String registrationNumber;

    @ManyToOne( fetch = FetchType.LAZY)
    @JoinColumn( name = "route_id")
    private BusRoute route ;

    @ManyToOne(optional=false,fetch=FetchType.LAZY)
    @JoinColumn(name="capacity_id",nullable=false)
    private SeatCapacity capacity;

    @Column( name = "departure_time")
    private LocalTime departureTime;

    @Column( name = "is_active")
    private boolean isActive;
}
