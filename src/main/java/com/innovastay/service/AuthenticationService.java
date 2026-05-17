package com.innovastay.service;

import com.innovastay.entity.Customer;
import com.innovastay.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final CustomerRepository customerRepo;

    public AuthenticationService(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    public boolean authenticateUser(String email, String password) {
        Customer user = customerRepo.findAll()
                .stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);

        return user != null && user.getPassword().equals(password);
    }
}
