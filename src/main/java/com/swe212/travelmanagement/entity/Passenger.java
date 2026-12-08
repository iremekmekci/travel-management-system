package com.swe212.travelmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "passengers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 16, nullable = false)
    private String name;

    @Column(length = 32)
    private String address;

    @Column(length = 16)
    private String telephone;

    @Column(name = "image_path")
    private String imagePath;
}
