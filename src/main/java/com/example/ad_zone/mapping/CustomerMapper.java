package com.example.ad_zone.mapping;

import com.example.ad_zone.dto.CustomerDTO;
import com.example.ad_zone.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    CustomerDTO toDTO(Customer customer);
    Customer toEntity(CustomerDTO dto);

    List<CustomerDTO> toDTOs(List<Customer> customers);
    List<Customer> toEntities(List<CustomerDTO> dtos);

}

