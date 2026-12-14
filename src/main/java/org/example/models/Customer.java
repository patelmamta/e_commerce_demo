package org.example.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity(name = "customers")
@Data
public class Customer extends BaseModel {
    private String name;
    private String email;

    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            orphanRemoval = false
    )
//    1 : M
//    custome - orders
    private List<Order> orders;

}
