package com.example.springstudy_2025.order.entity;

import com.example.springstudy_2025.item.entity.Item;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class OrderItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 주문에 속하는가
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable=false)
    @Setter
    private Order order;

    // 어떤 상품인가
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable=false)
    private Item item;

    @Column(nullable=false)
    private int quantity;

    // 주문 시 단가 스냅샷
    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal unitPrice;

    // 금액 = unitPrice * qty
    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal lineAmount;

    @PrePersist @PreUpdate
    void calcLineAmount() {
        if (unitPrice == null) unitPrice = item.getPrice();
        this.lineAmount = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
