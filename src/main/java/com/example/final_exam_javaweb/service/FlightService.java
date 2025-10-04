package com.example.final_exam_javaweb.service;

import com.example.final_exam_javaweb.model.entity.Flight;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FlightService {
    List<Flight> findAll();
    Flight findById(int id);
    boolean save(Flight flight);
    boolean update(Flight flight);

    String uploadImage(MultipartFile file);


}
