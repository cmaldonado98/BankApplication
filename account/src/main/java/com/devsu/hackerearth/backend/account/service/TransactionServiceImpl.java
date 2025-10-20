package com.devsu.hackerearth.backend.account.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.account.exception.AccountNotFoundException;
import com.devsu.hackerearth.backend.account.exception.InsufficientFundsException;
import com.devsu.hackerearth.backend.account.exception.InvalidTransactionException;
import com.devsu.hackerearth.backend.account.exception.TransactionNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDto> getAll() {
        return transactionRepository.findAll()
                .stream()
                .map(this::transformToTransactionDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(
                        String.format("Transaction not found with id %s", id.toString())));
        return transformToTransactionDto(transaction);
    }

    @Override
    public TransactionDto create(TransactionDto transactionDto) {

        if (transactionDto.getAmount() == 0) {
            throw new InvalidTransactionException(
                    String.format("Account not found with id: %s", transactionDto.getAccountId().toString()));
        }

        Account existAccount = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Account not found with id: %s", transactionDto.getAccountId().toString())));

        if (!existAccount.getIsActive()) {
            throw new IllegalStateException("Cannot create transaction for inactive account");
        }

        Double currentBalance = transactionRepository
                .findFirstByAccountIdOrderByDateDescIdDesc(existAccount.getId())
                .map(Transaction::getBalance)
                .orElse(existAccount.getInitialAmount());

        Double amount = transactionDto.getAmount();
        Double newBalance = Double.sum(currentBalance, amount);

        if (newBalance < 0) {
            throw new InsufficientFundsException("Balance is not available");
        }

        Transaction transaction = new Transaction();
        transaction.setDate(new Date());
        transaction.setType(transactionDto.getType());
        transaction.setAmount(amount);
        transaction.setBalance(newBalance);
        transaction.setAccountId(existAccount.getId());

        Transaction savedTransaction = transactionRepository.save(transaction);

        return transformToTransactionDto(savedTransaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        List<Account> accounts = accountRepository.findByClientId(clientId);

        if (accounts.isEmpty()) {
            throw new AccountNotFoundException(String.format("No accounts found for client id %s", clientId));
        }

        List<Long> accountIds = accounts.stream()
                .map(Account::getId)
                .collect(Collectors.toList());

        List<Transaction> transactions = transactionRepository.findByAccountIdsAndDateBetween(accountIds,
                dateTransactionStart, dateTransactionEnd);

        List<BankStatementDto> bankStatements = new ArrayList<>();

        for (Transaction transaction : transactions) {
            Account account = accounts.stream()
                    .filter(ac -> ac.getId().equals(transaction.getAccountId()))
                    .findFirst()
                    .orElse(null);
            if (account != null) {
                bankStatements.add(BankStatementDto.builder()
                        .date(transaction.getDate())
                        .client("Client " + clientId)
                        .accountNumber(account.getNumber())
                        .accountType(account.getType())
                        .initialAmount(account.getInitialAmount())
                        .isActive(account.getIsActive())
                        .transactionType(transaction.getType())
                        .amount(transaction.getAmount())
                        .balance(transaction.getBalance())
                        .build());
            }
        }
        return bankStatements;
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getLastByAccountId(Long accountId) {
        Transaction lastTransaction = transactionRepository.findFirstByAccountIdOrderByDateDescIdDesc(accountId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        String.format("No transactions found for account id %s", accountId)));

        return transformToTransactionDto(lastTransaction);
    }

    private TransactionDto transformToTransactionDto(Transaction transaction) {
        return TransactionDto.builder()
                .id(transaction.getId())
                .date(transaction.getDate())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .balance(transaction.getBalance())
                .accountId(transaction.getAccountId())
                .build();
    }

}
