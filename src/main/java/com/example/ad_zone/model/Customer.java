package com.example.ad_zone.model;

import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // מזהה אוטומטי

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;
    private String name;

}
