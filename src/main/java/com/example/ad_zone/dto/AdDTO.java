package com.example.ad_zone.dto;

import com.example.ad_zone.model.AdPackage;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
public class AdDTO {

    private Integer id;
    private LocalDate createdAt;
    private int enters;
    private boolean active;
    private int region;
    private String customerEmail;
    private String src;


    private AdPackage typeOfPackage;
}
