package com.example.ad_zone.service;

import com.example.ad_zone.model.Ad;
import com.example.ad_zone.model.Customer;
import com.example.ad_zone.repository.AdRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdService implements IAdService{

    private final AdRepository adRepository;

    public AdService(AdRepository _adRepository) {
        adRepository = _adRepository;
    }

    @Override
    public List<Ad> getAllAds() {
        return adRepository.findAll();
    }

    @Override
    public Optional<Ad> getAdById(Integer id) {
        return adRepository.findById(id);
    }

    @Override
    public void addAd(Ad ad) {
        adRepository.save(ad);
    }

    @Override
    public boolean updateAd(Ad ad) {
        Optional<Ad> a = adRepository.findById(ad.getId());
        if(a.isPresent()){
            adRepository.save(ad);
            return true;
        }
        else
            return false;
    }

    @Override
    public boolean deleteAd(Integer id) {
        if(adRepository.existsById(id)){
            adRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
