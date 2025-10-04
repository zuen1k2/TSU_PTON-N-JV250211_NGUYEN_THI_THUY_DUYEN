package com.example.final_exam_javaweb.service.imp;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.final_exam_javaweb.model.entity.Flight;
import com.example.final_exam_javaweb.repository.FlightRepository;
import com.example.final_exam_javaweb.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class FlightServiceImp implements FlightService {
    @Autowired
    private FlightRepository flightRepository;
    @Autowired
    private Cloudinary cloudinary;
    @Override
    public List<Flight> findAll() {
        return flightRepository.findAll();
    }
    @Override
    public Flight findById(int id) {
        return flightRepository.findById(id);
    }
    @Override
    public boolean save(Flight flight) {
        return flightRepository.save(flight);
    }
    @Override
    public boolean update(Flight flight) {
        return flightRepository.update(flight);
    }

    @Override
    public String uploadImage(MultipartFile file) {
        try{
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto"));
            return (String) ((java.util.Map<?, ?>) uploadResult).get("secure_url");
        }catch (IOException e){
            throw new RuntimeException("Upload image failed",e);

        }
    }
}
