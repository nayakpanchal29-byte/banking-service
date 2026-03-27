package com.banking.repository;

import com.banking.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LoanRepository extends JpaRepository<Loan, UUID> {

    List<Loan> findByCustomerId(UUID customerId);

    List<Loan> findByCustomerIdAndStatus(UUID customerId, String status);

    Optional<Loan> findByLoanRef(String loanRef);
}
