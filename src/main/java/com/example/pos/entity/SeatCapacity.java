package com.example.pos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Table(name = "seat_capacity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatCapacity {

    @Id
    @Column( name = "capacity_id")
    private Long id;

    @Column(nullable=false,unique=true,length=20, name = "capacity_code")
    private String capacityCode;

    @Column(nullable=false,length=100, name = "capacity_name")
    private String capacityName;

    @Column(nullable=false, name = "total_seats")
    private Integer totalSeats;
}
