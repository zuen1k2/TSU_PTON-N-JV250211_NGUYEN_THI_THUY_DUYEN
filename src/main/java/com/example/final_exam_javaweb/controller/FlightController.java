package com.example.final_exam_javaweb.controller;

import com.example.final_exam_javaweb.model.dto.FlightDTO;
import com.example.final_exam_javaweb.model.entity.Flight;
import com.example.final_exam_javaweb.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;
    @GetMapping
    public String listFlights(Model model){
        model.addAttribute("flights",flightService.findAll());
        return "/flights";
    }
    @GetMapping("/add")
    public String showAddFlightForm(Model model){
        model.addAttribute("flight",new FlightDTO());
        return "addFlight";
    }
    @PostMapping("/add")
    public String addFlight(@Valid @ModelAttribute ("flight") FlightDTO flightDTO, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "addFlight";
        }
        String imageUrl = flightService.uploadImage(flightDTO.getImage());
        Flight flight = new Flight();
        flight.setFlightName(flightDTO.getFlightName());
        flight.setStarting(flightDTO.getStarting());
        flight.setDestination(flightDTO.getDestination());
        flight.setDepartureDate(flightDTO.getDepartureDate());
        flight.setTravelTime(flightDTO.getTravelTime());
        flight.setTimeUnit(flightDTO.getTimeUnit());
        flight.setImage(imageUrl);
        flight.setStatus(flightDTO.getStatus());
        flightService.save(flight);
        return "redirect:/flights";
    }
    @GetMapping("/edit/{id}")
    public String showEditFlightForm(@PathVariable int id, Model model){
        Flight flight = flightService.findById(id);
        if(flight == null){
            return "redirect:/flights";
        }
        FlightDTO flightDTO = new FlightDTO();
        flightDTO.setId(flight.getId());
        flightDTO.setFlightName(flight.getFlightName());
        flightDTO.setStarting(flight.getStarting());
        flightDTO.setDestination(flight.getDestination());
        flightDTO.setDepartureDate(flight.getDepartureDate());
        flightDTO.setTravelTime(flight.getTravelTime());
        flightDTO.setTimeUnit(flight.getTimeUnit());
        flightDTO.setOldImageUrl(flight.getImage());
        flightDTO.setStatus(flight.getStatus());
        model.addAttribute("flight",flightDTO);
        return "updateFlight";
    }
    @PostMapping("/edit/{id}")
    public String updateFlight (@PathVariable("id") int id,@Valid @ModelAttribute ("flight") FlightDTO flightDTO,
                                BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "updateFlight";
        }
        Flight flight = flightService.findById(id);
        if(flight == null){
            return "redirect:/flights";
        }

        flight.setFlightName(flightDTO.getFlightName());
        flight.setStarting(flightDTO.getStarting());
        flight.setDestination(flightDTO.getDestination());
        flight.setDepartureDate(flightDTO.getDepartureDate());
        flight.setTravelTime(flightDTO.getTravelTime());
        flight.setTimeUnit(flightDTO.getTimeUnit());
        if (flightDTO.getImage() != null && !flightDTO.getImage().isEmpty()) {
            String imageUrl = flightService.uploadImage(flightDTO.getImage());
            flight.setImage(imageUrl);
        } else {
            flight.setImage(flightDTO.getOldImageUrl());
        }
        flightService.update(flight);
        model.addAttribute("message","Cap nhat chuyen bay thanh cong!");
        return "redirect:/flights";
    }


    }



