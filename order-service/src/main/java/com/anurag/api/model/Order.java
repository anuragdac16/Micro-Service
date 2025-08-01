package com.anurag.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table (name ="Order-detail")
public class Order {

    @Id
    @GeneratedValue
    private Long orderId;
    private Double amount;
    private String name;
    private String description;
    private String paymentStatus;
}
