package com.mtbc.account_service.entity;

import com.mtbc.account_service.enums.AccountType;
import javax.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class CustomerAccount {
    @Id
    @GeneratedValue
    private Long id;

    private Long accountNumber;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private BigDecimal availableBalance;

    @ManyToOne
    @JoinColumn(name="account_id")
    private Account account;
}
