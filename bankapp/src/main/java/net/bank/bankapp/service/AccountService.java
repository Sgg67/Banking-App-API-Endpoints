package net.bank.bankapp.service;

import net.bank.bankapp.dto.AccountDto;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccount(Long accountID);

    List<AccountDto> getAllAccounts();

    void deleteAccount(Long accountId);

    void withdraw(Long accountId, double withdrawAmount);

    void deposit(Long accountId, double depositAmount);
}
