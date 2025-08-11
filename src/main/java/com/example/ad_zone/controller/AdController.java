package com.example.ad_zone.controller;

import com.example.ad_zone.dto.AdDTO;
import com.example.ad_zone.mapping.AdMapper;
import com.example.ad_zone.model.Ad;
import com.example.ad_zone.service.AdService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/ads")
public class AdController {

    private final AdService adService;
    private final AdMapper adMapper;

    public AdController(AdService adService, AdMapper adMapper) {
        this.adService = adService;
        this.adMapper = adMapper;
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<AdDTO>> getAllAds() {
        List<Ad> ads = adService.getAllAds();
        List<AdDTO> dtos = adMapper.toDTO(ads);
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<AdDTO> getAdById(@PathVariable Integer id) {
        Optional<Ad> ad = adService.getAdById(id);
        if (ad.isPresent()) {
            AdDTO adDTO = adMapper.toDTO(ad.get());
            return ResponseEntity.ok(adDTO);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> addAd(@RequestBody AdDTO dto) {
        adService.addAd(adMapper.toEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping
    public ResponseEntity<Void> updateAd(@RequestBody AdDTO dto) {
        boolean updated = adService.updateAd(adMapper.toEntity(dto));
        if (updated) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAd(@PathVariable Integer id) {
        boolean deleted = adService.deleteAd(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
