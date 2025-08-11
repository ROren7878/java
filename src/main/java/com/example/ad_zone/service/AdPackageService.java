package com.example.ad_zone.service;

import com.example.ad_zone.model.AdPackage;
import com.example.ad_zone.repository.AdPackageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdPackageService implements IAdPackageService {

    private final AdPackageRepository adPackageRepository;

    public AdPackageService(AdPackageRepository _Ad_packageRepository) {
        adPackageRepository = _Ad_packageRepository;
    }

    @Override
    public List<AdPackage> getAllAdPackages() {
        return adPackageRepository.findAll();
    }

    @Override
    public Optional<AdPackage> getAdPackageById(Integer id) {
        return adPackageRepository.findById(id);
    }

    @Override
    public void addAdPackage(AdPackage adPackage) {
        adPackageRepository.save(adPackage);
    }

    @Override
    public boolean updateAdPackage(AdPackage adPackage) {
        Optional<AdPackage> ap = adPackageRepository.findById(adPackage.getId());
        if(ap.isPresent()){
            adPackageRepository.save(adPackage);
            return true;
        }
        else
            return false;
    }

    @Override
    public boolean deleteAdPackage(Integer id) {
        if(adPackageRepository.existsById(id)){
            adPackageRepository.deleteById(id);
            return true;
        }
       return false;
    }
}
