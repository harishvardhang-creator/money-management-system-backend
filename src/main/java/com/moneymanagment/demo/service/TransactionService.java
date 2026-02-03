package com.moneymanagment.demo.service;

import com.moneymanagment.demo.Repository.TransactionRepository;
import com.moneymanagment.demo.models.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    TransactionRepository repo;

    public Transaction add(Transaction t) {
        t.setCreatedAt(LocalDateTime.now());
        return repo.save(t);
    }

    public Transaction update(String id , Transaction t) {
        Transaction old = repo.findById(id).get();

        Long hours = Duration.between(old.getCreatedAt(), LocalDateTime.now()).toHours();

        if(hours > 12) {
            throw new RuntimeException("cannot edit after 12");
        }
        t.setId(id);
        t.setCreatedAt(old.getCreatedAt());

        return repo.save(t);
    }

    public List<Transaction> all() {
        return repo.findAll();
    }

    public List<Transaction> filterByDivision(String id) {
        return repo.findByDivision(id);
    }

    public List<Transaction> between(LocalDateTime from , LocalDateTime to) {
        return repo.findByDateTimeBetween(from , to);
    }
}
