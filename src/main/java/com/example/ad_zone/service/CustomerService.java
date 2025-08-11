package com.example.ad_zone.service;

import com.example.ad_zone.model.Customer;
import com.example.ad_zone.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService{

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository _customerRepository) {
        customerRepository = _customerRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    @Override
    public Customer getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    @Override
    public void addCustomer(Customer customer) {
        customerRepository.save(customer);
    }

    @Override
    public boolean updateCustomer(String email, Customer customer) {
        Customer existingCustomer = customerRepository.findByEmail(email);
        if (existingCustomer == null) {
            // אם לא נמצא לקוח עם האימייל הישן — אין מה לעדכן
            return false;
        }
        // עדכון שדות לפי הנתונים מה-DTO, כולל מייל חדש אם יש
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setName(customer.getName());
        existingCustomer.setPhone(customer.getPhone());

        customerRepository.save(existingCustomer);
        return true;
    }


    @Override
    public boolean deleteCustomer(Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
