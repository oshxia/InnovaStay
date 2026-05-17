package com.innovastay.service;

import com.innovastay.entity.Payment;
import com.innovastay.entity.Customer;
import com.innovastay.entity.Room;
import com.innovastay.entity.Booking;
import com.innovastay.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public List<Payment> findAll() {
        return repo.findAll();
    }

    public boolean processPayment(Payment payment) {
        if (payment.getAmount() > 0 && payment.getMethod() != null) {
            payment.markSuccess();
            repo.save(payment);
            return true;
        }
        payment.markFailed();
        repo.save(payment);
        return false;
    }

    public String generateReceipt(Customer customer, Room room, Booking booking) {
        return "Receipt: " + customer.getUsername() + " booked " + room.getType() +
                " | Status: " + booking.getStatus() + " | Amount: ₱" + room.getPrice();
    }
}
