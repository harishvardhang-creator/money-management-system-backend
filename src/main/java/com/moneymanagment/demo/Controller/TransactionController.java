package com.moneymanagment.demo.Controller;
import com.moneymanagment.demo.Repository.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.moneymanagment.demo.models.Transaction;
import com.moneymanagment.demo.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class TransactionController {

    private static final Logger logger = LoggerFactory.getLogger(TransactionController.class);

    @Autowired
    TransactionService service;

    @Autowired
    TransactionRepository repo;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Transaction t) {
        try {
            // Proper logging
            logger.info("Received transaction: {}", t);

            Transaction saved = service.add(t);
            logger.info("Saved transaction: {}", saved);

            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            logger.error("Error saving transaction", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving transaction: " + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody Transaction t) {
        try {
            Transaction updated = service.update(id, t);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating transaction: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> all() {
        try {
            List<Transaction> transactions = service.all();
            return ResponseEntity.ok(transactions);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching transactions: " + e.getMessage());
        }
    }

    @GetMapping("/division/{d}")
    public ResponseEntity<?> byDivision(@PathVariable String d) {
        try {
            return ResponseEntity.ok(service.filterByDivision(d));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching by division: " + e.getMessage());
        }
    }

    @GetMapping("/between")
    public ResponseEntity<?> between(@RequestParam String from, @RequestParam String to) {
        try {
            return ResponseEntity.ok(
                    service.between(LocalDateTime.parse(from), LocalDateTime.parse(to))
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching between dates: " + e.getMessage());
        }
    }


}
