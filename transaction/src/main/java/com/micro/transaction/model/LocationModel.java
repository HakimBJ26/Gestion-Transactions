package com.micro.transaction.model;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity(name = "TransactionLocation")
@Table(name = "transaction_locations")
public class LocationModel {
    @Id
    private Integer id;
    private String address;
    private String city;
    @Column(name = "zip_code")
    private Integer zipCode;
}
