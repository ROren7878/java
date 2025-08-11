package com.example.ad_zone.mapping;

import com.example.ad_zone.dto.AdDTO;
import com.example.ad_zone.model.Ad;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface AdMapper {
//    AdMapper INSTANCE = Mappers.getMapper(AdMapper.class);

    AdDTO toDTO(Ad ad);
    Ad toEntity(AdDTO adDTO);

    List<AdDTO> toDTO(List<Ad> ads);
    List<Ad> toEntities(List<AdDTO> adDTOs);

}
