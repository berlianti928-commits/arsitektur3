package com.yervita.order.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "orders") 
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long produkId;    
    private Long pelangganId;
    private int jumlah;
    private double total;
}
