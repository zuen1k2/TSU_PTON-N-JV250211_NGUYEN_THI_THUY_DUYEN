package com.example.final_exam_javaweb.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "fights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
    private int id;
    @Column(name = "flight_name", nullable = false,columnDefinition = "varchar(100)")
    private String flightName;
    @Column(name = "starting_point",nullable = false, columnDefinition = "varchar(255)")
    private String starting;
    @Column(name = "destination", nullable = false,columnDefinition = "varchar(255)")
    private String destination;
    @Column(name = "departure_date", nullable = false)
    private LocalDate departureDate;
    @Column(name = "travel_time",nullable = false)
    private int travelTime;
    @Column(name = "time_unit", nullable = false)
    private String timeUnit;
    @Column(name = "travel_image", nullable = false)
    private String image;
    private byte status = 1;

}
