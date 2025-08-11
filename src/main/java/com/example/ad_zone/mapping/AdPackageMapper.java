package com.example.ad_zone.mapping;


import com.example.ad_zone.dto.AdPackageDTO;
import com.example.ad_zone.model.AdPackage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface AdPackageMapper {

    //AdPackageMapper INSTANCE = Mappers.getMapper(AdPackageMapper.class);

    AdPackageDTO toDTO(AdPackage adPackage);
    AdPackage toEntity(AdPackageDTO adPackageDTO);

    List<AdPackageDTO> toDTOs(List<AdPackage> adPackages);
    List<AdPackage> toEntities(List<AdPackageDTO> adPackageDTOS);
}
