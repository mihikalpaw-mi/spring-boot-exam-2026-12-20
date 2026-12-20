package com.example.pos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "capacity_seat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapacitySeat {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false,fetch=FetchType.LAZY)
    @JoinColumn(name="capacity_id",nullable=false)
    private SeatCapacity capacity;

    @Column(name="seat_number",nullable=false)
    private Integer seatNumber;
}
