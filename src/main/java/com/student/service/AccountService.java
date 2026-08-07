package com.student.service;

import java.util.List;

import com.student.entity.Account;

public interface AccountService {

    Account saveAccount(Account account);

    Account getAccountById(int accountId);

    List<Account> getAllAccounts();

    Account updateAccount(int accountId, Account account);

    String deleteAccount(int accountId);

    Account getAccountByNumber(String bankAccountNo);
}