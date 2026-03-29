package com.mtbc.account_service.repository;

import com.mtbc.account_service.entity.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, Long> {
    boolean existsByAccountNumber(Long customerNumber);
}
