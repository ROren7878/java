package com.example.ad_zone.controller;

import com.example.ad_zone.dto.CustomerDTO;
import com.example.ad_zone.mapping.CustomerMapper;
import com.example.ad_zone.model.Customer;
import com.example.ad_zone.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
class CustomerController {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;


    public CustomerController(CustomerService customerService,  CustomerMapper customerMapper) {
        this.customerService = customerService;
        this.customerMapper = customerMapper;
    }

    @GetMapping("/getAll")
    public List<CustomerDTO> getAll() {
        return customerMapper.toDTOs(customerService.getAllCustomers());
    }

    @GetMapping("/getById/{id}")
    public CustomerDTO getById(@PathVariable Long id) {
        return customerMapper.toDTO(customerService.getCustomerById(id));
    }

    @GetMapping("/getByEmail/{email}")
    public CustomerDTO getByEmail(@PathVariable String email) {
        return customerMapper.toDTO(customerService.getCustomerByEmail(email));
    }

    @PostMapping
    public ResponseEntity<Void> createCustomer(@RequestBody CustomerDTO dto) {
        System.out.println("Received DTO: " + dto);
        if (dto.getEmail() == null || dto.getEmail().isEmpty()) {
            System.out.println("Email is missing");
            return ResponseEntity.badRequest().build();
        }
        Customer customer = customerMapper.toEntity(dto);
        System.out.println("Mapped Customer entity: " + customer);
        if (customer.getEmail() == null || customer.getEmail().isEmpty()) {
            System.out.println("Customer email is missing after mapping");
            return ResponseEntity.badRequest().build();
        }
        customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }



    @PutMapping("/{email}")
    public ResponseEntity<Void> updateCustomer(@PathVariable String email, @RequestBody CustomerDTO dto) {
        boolean updated = customerService.updateCustomer(email, customerMapper.toEntity(dto));
        if (updated) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        boolean deleted = customerService.deleteCustomer(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }



}
