package com.example.ad_zone.service;

import com.example.ad_zone.model.Customer;

import java.util.List;

public interface ICustomerService {
    public List<Customer> getAllCustomers();
    public Customer getCustomerById(Long id);

    public Customer getCustomerByEmail(String email);
    public void addCustomer(Customer customer);
    public boolean updateCustomer(String email, Customer customer);
    public boolean deleteCustomer(Long id);
}
