package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Account;
import com.student.response.APIResponse;
import com.student.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<APIResponse<Account>> saveAccount(@RequestBody @Valid Account account) {

        return new ResponseEntity<>(
                new APIResponse<>(HttpStatus.CREATED.value(),
                        "Account Saved Successfully",
                        accountService.saveAccount(account)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<APIResponse<Account>> getAccountById(@PathVariable int accountId) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Account Found",
                        accountService.getAccountById(accountId)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Account>>> getAllAccounts() {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Accounts Retrieved Successfully",
                        accountService.getAllAccounts()));
    }

    @PutMapping("/{accountId}")
    public ResponseEntity<APIResponse<Account>> updateAccount(
            @PathVariable int accountId,
            @RequestBody @Valid Account account) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Account Updated Successfully",
                        accountService.updateAccount(accountId, account)));
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<APIResponse<String>> deleteAccount(@PathVariable int accountId) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        accountService.deleteAccount(accountId),
                        null));
    }

    @GetMapping("/number/{accountNo}")
    public ResponseEntity<APIResponse<Account>> getAccountByNumber(@PathVariable String accountNo) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Account Found",
                        accountService.getAccountByNumber(accountNo)));
    }
}