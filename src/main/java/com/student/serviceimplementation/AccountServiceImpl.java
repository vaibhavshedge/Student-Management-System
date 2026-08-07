package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Account;
import com.student.exception.AccountNotFoundException;
import com.student.repository.AccountRepository;
import com.student.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account saveAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account getAccountById(int accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account Not Found"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account updateAccount(int accountId, Account account) {

        Account dbAccount = getAccountById(accountId);

        dbAccount.setAccountType(account.getAccountType());
        dbAccount.setBankAccountNo(account.getBankAccountNo());

        return accountRepository.save(dbAccount);
    }

    @Override
    public String deleteAccount(int accountId) {

        Account account = getAccountById(accountId);
        accountRepository.delete(account);

        return "Account Deleted Successfully";
    }

    @Override
    public Account getAccountByNumber(String bankAccountNo) {

        return accountRepository.findByBankAccountNo(bankAccountNo)
                .orElseThrow(() -> new AccountNotFoundException("Account Not Found"));
    }

}