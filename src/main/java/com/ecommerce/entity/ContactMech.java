package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Contact_Mech")
@Data
public class ContactMech {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contact_mech_id")
    private Integer contactMechId;

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "street_address")
    private String streetAddress;

    private String city;
    private String state;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "phone_number")
    private String phoneNumber;

    private String email;
}