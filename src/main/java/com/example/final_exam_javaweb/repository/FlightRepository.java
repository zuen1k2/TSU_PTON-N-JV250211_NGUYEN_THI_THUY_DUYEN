package com.example.final_exam_javaweb.repository;

import com.example.final_exam_javaweb.model.entity.Flight;

import java.util.List;

public interface FlightRepository {
    List<Flight> findAll();
    Flight findById(int id);
    boolean save(Flight flight);
    boolean update(Flight flight);

}
