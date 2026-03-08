package com.eazyBytes.accounts.mapper;

import com.eazyBytes.accounts.dto.AccountsDto;
import com.eazyBytes.accounts.entity.Accounts;
import org.hibernate.dialect.function.array.ArrayViaElementArgumentReturnTypeResolver;

public class AccountsMapper {

    public static AccountsDto mapToAccountsDto(Accounts accounts,AccountsDto accountsDto){
        accountsDto.setAccountNumber(accounts.getAccountNumber());
        accountsDto.setBranchAddress(accounts.getBranchAddress());
        accountsDto.setAccountType(accounts.getAccountType());
        return accountsDto;
    }

    public static Accounts mapToAccounts(AccountsDto accountsDto,Accounts accounts){
        accounts.setAccountNumber(accountsDto.getAccountNumber());
        accounts.setAccountType(accountsDto.getAccountType());
        accounts.setAccountNumber(accountsDto.getAccountNumber());
        return accounts;
    }
}
