package com.innovastay.service;

import com.innovastay.entity.Customer;
import com.innovastay.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public boolean registerUser(String username, String email, String password) {
        if (repo.findAll().stream().anyMatch(c -> c.getEmail().equalsIgnoreCase(email))) {
            return false; // email already exists
        }
        Customer newUser = new Customer();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(password);
        repo.save(newUser);
        return true;
    }

    public Customer findUserByEmail(String email) {
        return repo.findAll().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public List<Customer> getAllUsers() {
        return repo.findAll();
    }
}
