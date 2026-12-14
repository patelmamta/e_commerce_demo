package org.example.models;

import jakarta.persistence.*;
import lombok.Data;
import org.example.enums.OrderStatus;

import java.util.List;

@Entity(name = "orders")
@Data
public class Order extends  BaseModel {
    private OrderStatus orderStatus;
    // order - order_item
    // 1 : M
    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true

    )
    private List<OrderItem> orderItems;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Payment> payments;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
