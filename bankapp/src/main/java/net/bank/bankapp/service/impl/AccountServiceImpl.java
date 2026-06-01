package net.bank.bankapp.service.impl;

import net.bank.bankapp.dto.AccountDto;
import net.bank.bankapp.entity.Account;
import net.bank.bankapp.exception.ResourceNotFoundException;
import net.bank.bankapp.mapper.AccountMapper;
import net.bank.bankapp.repository.AccountRepository;
import net.bank.bankapp.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount =  accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccount(Long accountID) {
        Account account = accountRepository.findById(accountID).orElseThrow(() -> new ResourceNotFoundException("account with this id does not exist: " + accountID));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map((account) -> AccountMapper.mapToAccountDto(account))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long accountId) {
        Account account = accountRepository.findById(accountId).orElseThrow(
                () -> new ResourceNotFoundException("That employee to be deleted does not exist: " + accountId)
        );

        accountRepository.deleteById(accountId);
    }

    @Override
    public void withdraw(Long accountId, double withdrawAmount) {
        Account account = accountRepository.findById(accountId).orElseThrow(
                () -> new ResourceNotFoundException("This particular account does not exist: " + accountId)
        );

       double currBalance = account.getBalance();
       currBalance -= withdrawAmount;

       account.setBalance(currBalance);
       accountRepository.save(account);
    }

    @Override
    public void deposit(Long accountId, double depositAmount) {
        Account account = accountRepository.findById(accountId).orElseThrow(
                () -> new ResourceNotFoundException("This particular account does not exist: " + accountId)
        );

        double currBalance = account.getBalance();
        currBalance += depositAmount;

        account.setBalance(currBalance);
        accountRepository.save(account);
    }
}
