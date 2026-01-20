package com.BankingApp.BankApplication.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.BankingApp.BankApplication.dto.AccountDto;
import com.BankingApp.BankApplication.entity.Account;
import com.BankingApp.BankApplication.mapper.AccountMapper;
import com.BankingApp.BankApplication.repository.AccountRepository;
import com.BankingApp.BankApplication.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

	private AccountRepository accountRepository;
	
	
	public AccountServiceImpl(AccountRepository accountRepository) {
		super();
		this.accountRepository = accountRepository;
	}

	

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		
		Account account =AccountMapper.maptoAccount(accountDto);
		Account savedAccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}



	@Override
	public AccountDto getAccountById(Long id) {
		
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account doesnot exist"));
		
		
		return AccountMapper.mapToAccountDto(account);
	}



	@Override
	public AccountDto deposit(Long id, double amount) {
		
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account doesnot exist"));
		
		double totalBalance = account.getBalance() + amount;
		
		account.setBalance(totalBalance);
		
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}



	@Override
	public AccountDto withDraw(Long id, double amount) {
		
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account doesnot exist"));
		
		if(account.getBalance()< amount) {
			
			throw new RuntimeException("In-sufficient Balance");
		}
		
		double totalBalance = account.getBalance() - amount;
		
		account.setBalance(totalBalance);
		
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}



	@Override
	public List<AccountDto> getAllAccounts() {
		
		return accountRepository.findAll().stream()
		.map(account -> AccountMapper.mapToAccountDto(account))
		.collect(Collectors.toList());
		
	}



	@Override
	public void deleteAccount(Long id) {
		
		Account account = accountRepository
				.findById(id)
				.orElseThrow(()-> new RuntimeException("Account doesnot exist"));
		
		accountRepository.delete(account);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
