package net.bank.bankapp.controller;

import net.bank.bankapp.dto.AccountDto;
import net.bank.bankapp.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    private AccountService accountService;

    // Add Account REST API
    // Endpoint url: http://localhost:8080/api/accounts
    /* Sample body
    {
    "accountHolderName": "Sage",
    "balance": 10000
     }
     */
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }


    // Get Account REST API
    // EX Get URL: http://localhost:8080/api/accounts/1
    @GetMapping("{id}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable("id") long accountId){
        AccountDto accountDto = accountService.getAccount(accountId);
        return ResponseEntity.ok(accountDto);
    }

    // Get All Accounts REST API
    // Get URL: http://localhost:8080/api/accounts
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    // Delete a specific account REST API
    // EX Delete URL: http://localhost:8080/api/accounts/1
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable("id") Long accountId){
        accountService.deleteAccount(accountId);
        return ResponseEntity.ok("Employee successfully deleted");
    }

    // Withdraw money from your account REST API
    // Example Put URL: http://localhost:8080/api/accounts/3/25000/1
    @PutMapping("{id}/{amount}/{decision}")
    public ResponseEntity<String> withdraw(@PathVariable ("id") Long accountId, @PathVariable("amount") double transAmount, @PathVariable("decision") int decision){

        if(decision == 1){
            accountService.deposit(accountId, transAmount);
            return ResponseEntity.ok("Money deposited into account");
        } else if(decision == 2){
            accountService.withdraw(accountId, transAmount);
            return ResponseEntity.ok("Money withdrawn from account");
        }
        return ResponseEntity.ok("");
    }
}
