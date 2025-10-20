package com.devsu.hackerearth.backend.account.repository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devsu.hackerearth.backend.account.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

        List<Transaction> findByAccountIdOrderByDateDesc(Long accountId);

        List<Transaction> findByAccountIdAndDateBetweenOrderByDateAsc(Long accountId, LocalDateTime startDate,
                        LocalDateTime endDate);

        Optional<Transaction> findFirstByAccountIdOrderByDateDescIdDesc(Long accountId);

        Optional<Transaction> findTopByAccountIdOrderByDateDescIdDesc(Long acccountId);

        long countByAccountId(Long accountId);

        Boolean existsByAccountId(Long accountId);

        @Query("SELECT t FROM Transaction t WHERE t.accountId IN :accountIds AND t.date BETWEEN :startDate AND :endDate ORDER BY t.date ASC")
        List<Transaction> findByAccountIdsAndDateBetween(
                        @Param("accountIds") List<Long> accountIds,
                        @Param("startDate") Date startDate,
                        @Param("endDate") Date endDate);

}
