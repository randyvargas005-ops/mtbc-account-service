package com.mtbc.account_service.repository;

import com.mtbc.account_service.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByCustomerNumber(Long customerNumber);
    boolean existsByCustomerNumber(Long customerNumber);
}
