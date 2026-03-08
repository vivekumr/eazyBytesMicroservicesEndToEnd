package com.eazyBytes.accounts.service;


import com.eazyBytes.accounts.dto.CustomerDto;

public interface IAccountsService {
    void createAccount(CustomerDto customerDto);
}
