package com.mtbc.account_service.entity;

import javax.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private Long customerNumber;

    private String customerName;
    private String customerMobile;
    private String customerEmail;

    private String address1;
    private String address2;

    @OneToMany(mappedBy="account", cascade=CascadeType.ALL)
    private List<CustomerAccount> customerAccounts = new ArrayList<>();
}

