package org.example.models;

import ch.qos.logback.core.testUtil.StringListAppender;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity(name = "items")
@Data
public class Item extends  BaseModel {
    private String size;

    @OneToMany(
            mappedBy = "item",
            cascade = CascadeType.ALL,
            orphanRemoval = false
    )
//    Item - orderItems
//    1 : M
    List<OrderItem> orderItems;
    @ManyToOne
    @JoinColumn(name = "product_id")
//    item : product
//    M : 1
    Product product;

}
