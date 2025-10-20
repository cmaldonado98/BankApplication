package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.account.exception.AccountExistsException;
import com.devsu.hackerearth.backend.account.exception.AccountNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountDto> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(this::transformToAccountDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Account not found with id: %s", id.toString())));
        return transformToAccountDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        if (accountRepository.existsByNumber(accountDto.getNumber())) {
            throw new AccountExistsException(
                    String.format("Account with number %s already exists", accountDto.getNumber()));
        }

        Account account = transforToAccountEntity(accountDto);
        Account savedAccount = accountRepository.save(account);
        return transformToAccountDto(savedAccount);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        Account existAccount = accountRepository.findById(accountDto.getId())
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Account not found with id: %s", accountDto.getId().toString())));

        if (!existAccount.getNumber().equals(accountDto.getNumber())
                && accountRepository.existsByNumber(accountDto.getNumber())) {
            throw new AccountExistsException(
                    String.format("Account with number %s already exists", accountDto.getNumber()));
        }

        existAccount.setNumber(accountDto.getNumber());
        existAccount.setType(accountDto.getType());
        existAccount.setIsActive(accountDto.getIsActive());

        Account updatedAccount = accountRepository.save(existAccount);

        return transformToAccountDto(updatedAccount);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        Account existAccount = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Account not found with id: %s", id.toString())));

        existAccount.setIsActive(partialAccountDto.getIsActive());

        Account updatedAccount = accountRepository.save(existAccount);

        return transformToAccountDto(updatedAccount);
    }

    @Override
    public void deleteById(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new AccountNotFoundException(
                    String.format("Account not found with id: %s", id.toString()));
        }

        if (transactionRepository.existsByAccountId(id)) {
            throw new IllegalStateException("Cannot delete account with existing transacions");
        }

        accountRepository.deleteById(id);
    }

    private AccountDto transformToAccountDto(Account account) {
        return AccountDto.builder()
                .id(account.getId())
                .number(account.getNumber())
                .type(account.getType())
                .initialAmount(account.getInitialAmount())
                .isActive(account.getIsActive())
                .clientId(account.getClientId())
                .build();
    }

    private Account transforToAccountEntity(AccountDto accountDto) {
        Account account = new Account();
        account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setIsActive(accountDto.getIsActive());
        account.setClientId(accountDto.getClientId());

        return account;
    }

}
