package com.BankingApp.BankApplication.service;

import java.util.List;

import com.BankingApp.BankApplication.dto.AccountDto;

public interface AccountService {
	
	AccountDto createAccount(AccountDto account);

	AccountDto getAccountById(Long id);
	
	AccountDto deposit(Long id, double amount);
	
	AccountDto withDraw(Long id, double amount);
	
	List<AccountDto> getAllAccounts();

	void deleteAccount(Long id);


}
