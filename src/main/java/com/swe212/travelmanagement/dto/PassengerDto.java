package com.swe212.travelmanagement.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PassengerDto {
    private Integer id;
    private String name;
    private String address;
    private String telephone;
    private String imagePath;
    private MultipartFile imageFile;
}
