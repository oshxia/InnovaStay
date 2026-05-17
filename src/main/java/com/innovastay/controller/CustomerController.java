package com.innovastay.controller;

import com.innovastay.entity.Customer;
import com.innovastay.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAll() { return service.getAllUsers(); }

    @PostMapping("/register")
    public boolean register(@RequestParam String username,
                            @RequestParam String email,
                            @RequestParam String password) {
        return service.registerUser(username, email, password);
    }

    @GetMapping("/find")
    public Customer findByEmail(@RequestParam String email) {
        return service.findUserByEmail(email);
    }
}
