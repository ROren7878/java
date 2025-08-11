package com.example.ad_zone.repository;

import com.example.ad_zone.model.AdPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AdPackageRepository extends JpaRepository<AdPackage, Integer> {

}
