package com.devsu.hackerearth.backend.account.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsu.hackerearth.backend.account.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByNumber(String number);

    Boolean existsByNumber(String number);

    List<Account> findByClientId(Long clientId);

    List<Account> findByClientIdAndIsActive(Long clientId, Boolean isActive);

    long countByClientId(Long clientId);

    Boolean existsByClientId(Long clientId);

}
