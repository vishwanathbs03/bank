package net.javaguides.bank.entity.mapper;

import net.javaguides.bank.dto.AccountDto;
import net.javaguides.bank.entity.Account;

public class AccountMapper {

    public static Account mapToaccount(AccountDto accountDto){
         Account account=new Account(
                 accountDto.getId(),
                 accountDto.getAccountHolderName(),
                 accountDto.getBalance()


         );
         return account;

    }
    public static AccountDto mapToaccountDto(Account account){
        AccountDto accountDto=new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()

        );
        return accountDto;

    }

}
