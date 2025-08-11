package com.example.ad_zone.service;

import com.example.ad_zone.model.Ad;
import com.example.ad_zone.model.AdPackage;

import java.util.List;
import java.util.Optional;

public interface IAdPackageService {
    public List<AdPackage> getAllAdPackages();
    public Optional<AdPackage> getAdPackageById(Integer id);
    public void addAdPackage(AdPackage adPackage);
    public boolean updateAdPackage(AdPackage adPackage);
    public boolean deleteAdPackage(Integer id);
}
