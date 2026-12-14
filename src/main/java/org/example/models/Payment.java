package org.example.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.PaymentStatus;

@Entity(name = "payments")
@Setter
@Getter
public class Payment extends BaseModel {
    private PaymentStatus paymentStatus;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
