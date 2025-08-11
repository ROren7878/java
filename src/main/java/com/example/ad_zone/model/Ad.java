package com.example.ad_zone.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "ad")
public class Ad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @CreationTimestamp
    private LocalDate createdAt;
    private int enters;
    private boolean active;
    private int region;
    private String customerEmail;
    private String src;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private AdPackage typeOfPackage;

}
