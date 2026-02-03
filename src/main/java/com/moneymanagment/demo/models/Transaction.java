package com.moneymanagment.demo.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "transaction")
public class Transaction {

    @Id
    private String id;
    private String userId;

    private String type;
    private double amount;

    private String category;
    private String division;

    private String description;
    private LocalDateTime dateTime = LocalDateTime.now();


    private LocalDateTime createdAt = LocalDateTime.now();
}
