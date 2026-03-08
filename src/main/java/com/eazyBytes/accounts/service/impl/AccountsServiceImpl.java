package com.eazyBytes.accounts.service.impl;

import com.eazyBytes.accounts.constants.AccountsConstants;
import com.eazyBytes.accounts.dto.CustomerDto;
import com.eazyBytes.accounts.entity.Accounts;
import com.eazyBytes.accounts.entity.Customer;
import com.eazyBytes.accounts.exception.CustomerAlreadyExistException;
import com.eazyBytes.accounts.mapper.CustomerMapper;
import com.eazyBytes.accounts.repository.AccountsRepository;
import com.eazyBytes.accounts.repository.CustomerRepository;
import com.eazyBytes.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistException("Customer Already Registered with given mobile number "+customerDto.getMobileNumber());
        }
        Customer savedCustomer=customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }

    private Accounts createNewAccount(Customer customer) {
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        return newAccount;
    }
}
