package com.banking.grpc;

import com.banking.proto.*;
import com.banking.entity.*;
import com.banking.repository.*;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// ── Account gRPC Service ──────────────────────────────────────────────────────
@GrpcService
class AccountGrpcService extends AccountServiceGrpc.AccountServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(AccountGrpcService.class);
    private final AccountRepository accountRepository;

    AccountGrpcService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public void getAccountSummary(
        AccountSummaryRequest request,
        StreamObserver<AccountSummaryResponse> responseObserver
    ) {
        try {
            List<Account> accounts = accountRepository
                .findByCustomerId(UUID.fromString(request.getCustomerId()));

            double totalBalance = accounts.stream()
                .filter(Account::isActive)
                .mapToDouble(a -> a.getBalance().doubleValue())
                .sum();

            AccountSummaryResponse response = AccountSummaryResponse.newBuilder()
                .addAllAccounts(accounts.stream().map(this::toProto).toList())
                .setTotalBalance(totalBalance)
                .setCurrency("INR")
                .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            log.error("getAccountSummary failed", e);
            responseObserver.onError(e);
        }
    }

    @Override
    public void getAccountById(
        AccountByIdRequest request,
        StreamObserver<AccountResponse> responseObserver
    ) {
        accountRepository.findById(UUID.fromString(request.getAccountId()))
            .ifPresentOrElse(
                account -> {
                    responseObserver.onNext(toProto(account));
                    responseObserver.onCompleted();
                },
                () -> responseObserver.onError(
                    io.grpc.Status.NOT_FOUND
                        .withDescription("Account not found: " + request.getAccountId())
                        .asRuntimeException()
                )
            );
    }

    @Override
    public void listAccounts(
        ListAccountsRequest request,
        StreamObserver<ListAccountsResponse> responseObserver
    ) {
        List<Account> accounts = accountRepository
            .findByCustomerId(UUID.fromString(request.getCustomerId()));

        responseObserver.onNext(
            ListAccountsResponse.newBuilder()
                .addAllAccounts(accounts.stream().map(this::toProto).toList())
                .setTotal(accounts.size())
                .build()
        );
        responseObserver.onCompleted();
    }

    private AccountResponse toProto(Account a) {
        return AccountResponse.newBuilder()
            .setAccountId(a.getId().toString())
            .setAccountNumber(a.getAccountNumber())
            .setAccountType(a.getAccountType().name())
            .setBalance(Money.newBuilder()
                .setAmount(a.getBalance().doubleValue())
                .setCurrency(a.getCurrency())
                .build())
            .setIsActive(a.isActive())
            .setCreatedAt(a.getCreatedAt().toString())
            .build();
    }
}

// ── Transaction gRPC Service ──────────────────────────────────────────────────
@GrpcService
class TransactionGrpcService extends TransactionServiceGrpc.TransactionServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(TransactionGrpcService.class);
    private final TransactionRepository transactionRepository;

    TransactionGrpcService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void getTransactionHistory(
        TransactionHistoryRequest request,
        StreamObserver<TransactionHistoryResponse> responseObserver
    ) {
        try {
            int days  = request.getDays()  > 0 ? request.getDays()  : 30;
            int limit = request.getLimit() > 0 ? request.getLimit() : 20;

            LocalDateTime since = LocalDateTime.now().minusDays(days);
            Page<Transaction> page = transactionRepository.findByAccountIdSince(
                UUID.fromString(request.getAccountId()),
                since,
                PageRequest.of(0, limit)
            );

            responseObserver.onNext(
                TransactionHistoryResponse.newBuilder()
                    .addAllTransactions(page.stream().map(this::toProto).toList())
                    .setCount((int) page.getTotalElements())
                    .build()
            );
            responseObserver.onCompleted();

        } catch (Exception e) {
            log.error("getTransactionHistory failed", e);
            responseObserver.onError(e);
        }
    }

    @Override
    public void getTransactionById(
        TransactionByIdRequest request,
        StreamObserver<TransactionResponse> responseObserver
    ) {
        transactionRepository.findById(UUID.fromString(request.getTransactionId()))
            .ifPresentOrElse(
                t -> {
                    responseObserver.onNext(toProto(t));
                    responseObserver.onCompleted();
                },
                () -> responseObserver.onError(
                    io.grpc.Status.NOT_FOUND
                        .withDescription("Transaction not found")
                        .asRuntimeException()
                )
            );
    }

    @Override
    public void searchTransactions(
        SearchTransactionsRequest request,
        StreamObserver<TransactionHistoryResponse> responseObserver
    ) {
        int days = request.getDays() > 0 ? request.getDays() : 90;
        LocalDateTime since = LocalDateTime.now().minusDays(days);

        List<Transaction> results = transactionRepository.searchByKeyword(
            UUID.fromString(request.getAccountId()),
            request.getKeyword(),
            since
        );

        responseObserver.onNext(
            TransactionHistoryResponse.newBuilder()
                .addAllTransactions(results.stream().map(this::toProto).toList())
                .setCount(results.size())
                .build()
        );
        responseObserver.onCompleted();
    }

    private TransactionResponse toProto(Transaction t) {
        return TransactionResponse.newBuilder()
            .setTransactionId(t.getId().toString())
            .setTransactionRef(t.getTransactionRef())
            .setType(t.getTransactionType().name())
            .setAmount(Money.newBuilder()
                .setAmount(t.getAmount().doubleValue())
                .setCurrency(t.getCurrency())
                .build())
            .setStatus(t.getStatus().name())
            .setDescription(t.getDescription() != null ? t.getDescription() : "")
            .setMerchant(t.getMerchant()     != null ? t.getMerchant()     : "")
            .setCategory(t.getCategory()     != null ? t.getCategory()     : "")
            .setCreatedAt(t.getCreatedAt().toString())
            .build();
    }
}

// ── Loan gRPC Service ─────────────────────────────────────────────────────────
@GrpcService
class LoanGrpcService extends LoanServiceGrpc.LoanServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(LoanGrpcService.class);
    private final LoanRepository loanRepository;

    LoanGrpcService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public void getLoanDetails(
        LoanDetailsRequest request,
        StreamObserver<LoanDetailsResponse> responseObserver
    ) {
        List<Loan> loans = loanRepository
            .findByCustomerId(UUID.fromString(request.getCustomerId()));

        double totalOutstanding = loans.stream()
            .mapToDouble(l -> l.getOutstandingAmount().doubleValue())
            .sum();

        responseObserver.onNext(
            LoanDetailsResponse.newBuilder()
                .addAllLoans(loans.stream().map(this::toProto).toList())
                .setTotalOutstanding(totalOutstanding)
                .build()
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getLoanById(
        LoanByIdRequest request,
        StreamObserver<LoanResponse> responseObserver
    ) {
        loanRepository.findById(UUID.fromString(request.getLoanId()))
            .ifPresentOrElse(
                loan -> {
                    responseObserver.onNext(toProto(loan));
                    responseObserver.onCompleted();
                },
                () -> responseObserver.onError(
                    io.grpc.Status.NOT_FOUND.withDescription("Loan not found").asRuntimeException()
                )
            );
    }

    private LoanResponse toProto(Loan l) {
        LoanResponse.Builder builder = LoanResponse.newBuilder()
            .setLoanId(l.getId().toString())
            .setLoanRef(l.getLoanRef())
            .setLoanType(l.getLoanType() != null ? l.getLoanType() : "")
            .setPrincipal(Money.newBuilder().setAmount(l.getPrincipalAmount().doubleValue()).setCurrency("INR").build())
            .setOutstanding(Money.newBuilder().setAmount(l.getOutstandingAmount().doubleValue()).setCurrency("INR").build())
            .setInterestRate(l.getInterestRate().doubleValue())
            .setTenureMonths(l.getTenureMonths())
            .setEmiAmount(Money.newBuilder().setAmount(l.getEmiAmount().doubleValue()).setCurrency("INR").build())
            .setStatus(l.getStatus());

        if (l.getNextEmiDate() != null) {
            builder.setNextEmiDate(l.getNextEmiDate().toString());
        }
        return builder.build();
    }
}
