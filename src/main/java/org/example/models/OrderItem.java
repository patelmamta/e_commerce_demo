package org.example.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "order_items")
@Getter
@Setter
public class OrderItem extends BaseModel {
    @ManyToOne
    @JoinColumn(name = "order_id")
//    order_item : order
//    1 : 1 , M : 1
    private Order order;

    @ManyToOne
    @JoinColumn(name = "item_id")
    // order_item : item
    // 1 : 1
    //  M : 1
    private Item item;

}
