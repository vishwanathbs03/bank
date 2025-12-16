package net.javaguides.bank.service.impl;

import net.javaguides.bank.dto.AccountDto;
import net.javaguides.bank.entity.Account;
import net.javaguides.bank.entity.mapper.AccountMapper;
import net.javaguides.bank.repository.AccountRepository;
import net.javaguides.bank.service.AccountService;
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
        Account account= AccountMapper.mapToaccount(accountDto);
        accountRepository.save(account);
        Account savedaccount =accountRepository.save(account);
        return AccountMapper.mapToaccountDto(savedaccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        return AccountMapper.mapToaccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));

         double total = account.getBalance()+amount;
         account.setBalance(total);
         Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToaccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
         if(account.getBalance() < amount) {
             throw new RuntimeException("Insufficient amount");
         }
         double total = account.getBalance() - amount;
         account.setBalance(total);
         Account savedAccount = accountRepository.save(account);

         return AccountMapper.mapToaccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream()
                .map(account -> AccountMapper.mapToaccountDto(account))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {

        Account account = accountRepository

                .findById(id)

                .orElseThrow(() -> new RuntimeException("Account does not exists"));

        accountRepository.deleteById(id);

    }


}
