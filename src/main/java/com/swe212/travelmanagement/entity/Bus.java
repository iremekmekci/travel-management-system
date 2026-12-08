package com.swe212.travelmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "busses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 16, nullable = false)
    private String agency;

    @Column(length = 16, nullable = false)
    private String origin;

    @Column(length = 16, nullable = false)
    private String destination;
}
