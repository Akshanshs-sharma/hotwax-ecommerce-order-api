package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "Order_Header")
@Data
public class OrderHeader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer orderId;

    @Column(name = "order_date")
    private java.time.LocalDate orderDate;  // Use LocalDate (import java.time.LocalDate)

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "shipping_contact_mech_id")
    private Integer shippingContactMechId;

    @Column(name = "billing_contact_mech_id")
    private Integer billingContactMechId;
}