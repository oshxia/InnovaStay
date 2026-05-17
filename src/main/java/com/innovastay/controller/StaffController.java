package com.innovastay.controller;

import com.innovastay.entity.Staff;
import com.innovastay.repository.StaffRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
public class StaffController {
    private final StaffRepository repo;

    public StaffController(StaffRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Staff> getAll() { return repo.findAll(); }

    @PostMapping
    public Staff add(@RequestBody Staff staff) {
        return repo.save(staff);
    }
}
