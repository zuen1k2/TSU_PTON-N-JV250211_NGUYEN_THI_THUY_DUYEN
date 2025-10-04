package com.example.final_exam_javaweb.model.dto;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class FlightDTO {
    private int id;
    @NotBlank(message = "flight name can not blank")
    private String flightName;
    @NotBlank(message = "starting can not blank")
    private String starting;
    @NotBlank(message = "destination can not blank")
    private String destination;
    @NotNull(message = "departureDate is required" )
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;
    @NotNull(message = "travel time is required")
    private int travelTime;
    @NotBlank(message = "time unit can not blank")
    private String timeUnit;
    @NotNull(message = "image is required")
    private MultipartFile image;
    private String oldImageUrl;

    private byte status = 1;

}
