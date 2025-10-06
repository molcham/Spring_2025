package com.example.springstudy_2025.item.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;


@Entity
@Table(name = "items")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder

public class Item {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=100)
    private String name;           // 상품명

    @Column(nullable=false, length=100)
    private String brandName;      // 브랜드명

    @Column(nullable=false)
    private int stockQty;          // 재고

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal price;


    // 재고 유틸
    public void decreaseStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty must be > 0");
        if (this.stockQty < qty) throw new IllegalStateException("Not enough stock");
        this.stockQty -= qty;
    }
    public void increaseStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty must be > 0");
        this.stockQty += qty;
    }

}
