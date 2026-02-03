package com.moneymanagment.demo.Repository;

import com.moneymanagment.demo.models.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByDivision(String division);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByDateTimeBetween(LocalDateTime from , LocalDateTime to);

    List<Transaction> findByUserId(String userId);

}
