package com.example.ad_zone.service;

import com.example.ad_zone.model.Ad;

import java.util.List;
import java.util.Optional;

public interface IAdService {
    public List<Ad> getAllAds();
    Optional<Ad> getAdById(Integer id);    public void addAd(Ad ad);
    public boolean updateAd(Ad ad);
    public boolean deleteAd(Integer id);
}
