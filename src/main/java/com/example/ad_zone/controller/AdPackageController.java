package com.example.ad_zone.controller;

import com.example.ad_zone.dto.AdPackageDTO;
import com.example.ad_zone.mapping.AdPackageMapper;
import com.example.ad_zone.model.AdPackage;
import com.example.ad_zone.service.AdPackageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/adPackage")
public class AdPackageController {


    public final AdPackageService adPackageService;
    public final AdPackageMapper adPackageMapper;

    public AdPackageController(AdPackageService adPackageService, AdPackageMapper adPackageMapper){
        this.adPackageService = adPackageService;
        this.adPackageMapper = adPackageMapper;
    }

    @GetMapping("/getAll")
    public List<AdPackageDTO> getAll() {
        return adPackageMapper.toDTOs(adPackageService.getAllAdPackages());
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<AdPackageDTO> getById(@PathVariable Integer id) {
        Optional<AdPackage> optionalAdPackage = adPackageService.getAdPackageById(id);
        if (optionalAdPackage.isPresent()) {
            AdPackageDTO dto = adPackageMapper.toDTO(optionalAdPackage.get());
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }    }

    @PostMapping
    public ResponseEntity<Void> addAdPackage(@RequestBody AdPackageDTO dto) {
//        System.out.println("Received DTO: enters=" + dto.getEnters() + ", days=" + dto.getDays());
        AdPackage entity = adPackageMapper.toEntity(dto);
//        System.out.println("Mapped entity: enters=" + entity.getEnters() + ", days=" + entity.getDays());
        adPackageService.addAdPackage(entity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @PutMapping
    public ResponseEntity<Void> updateAdPackage(@RequestBody AdPackageDTO dto) {
        boolean updated = adPackageService.updateAdPackage(adPackageMapper.toEntity(dto));
        if (updated) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdPackage(@PathVariable Integer id) {
        boolean deleted = adPackageService.deleteAdPackage(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
