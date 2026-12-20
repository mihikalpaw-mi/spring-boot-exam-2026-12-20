package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "bus_route")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeId ;

    @Column( name = "route_code" , nullable = false , unique = true)
    private String routeCode ;

    @Column( name = "origin", nullable = false, length = 200)
    private String origin;

    @Column( name = "destination" , nullable = false, length = 200)
    private String destination ;

    @Column( name = "fare_per_seat", precision = 12, scale = 2)
    private BigDecimal farePerSeat;

    @Column( name = "is_active")
    private boolean isActive ;
}
