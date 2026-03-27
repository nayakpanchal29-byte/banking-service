package com.banking.repository;

import com.banking.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    /**
     * Recent transactions for an account since a given date, newest first.
     */
    @Query("""
            SELECT t FROM Transaction t
            WHERE t.account.id = :accountId
              AND t.createdAt  >= :since
            ORDER BY t.createdAt DESC
            """)
    Page<Transaction> findByAccountIdSince(
            @Param("accountId") UUID accountId,
            @Param("since")     LocalDateTime since,
            Pageable pageable
    );

    /**
     * Full-text keyword search across merchant name and description.
     */
    @Query("""
            SELECT t FROM Transaction t
            WHERE t.account.id = :accountId
              AND ( LOWER(t.merchant)    LIKE LOWER(CONCAT('%', :keyword, '%'))
                 OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')) )
              AND t.createdAt >= :since
            ORDER BY t.createdAt DESC
            """)
    List<Transaction> searchByKeyword(
            @Param("accountId") UUID accountId,
            @Param("keyword")   String keyword,
            @Param("since")     LocalDateTime since
    );

    /**
     * Transactions within a calendar month range.
     */
    @Query("""
            SELECT t FROM Transaction t
            WHERE t.account.id = :accountId
              AND t.createdAt >= :start
              AND t.createdAt  < :end
            ORDER BY t.createdAt DESC
            """)
    List<Transaction> findByAccountIdAndMonth(
            @Param("accountId") UUID accountId,
            @Param("start")     LocalDateTime start,
            @Param("end")       LocalDateTime end
    );

    Optional<Transaction> findByTransactionRef(String transactionRef);
}
