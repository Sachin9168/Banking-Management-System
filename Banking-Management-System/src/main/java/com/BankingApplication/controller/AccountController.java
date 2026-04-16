package com.BankingApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.BankingApplication.dto.AccountType;
import com.BankingApplication.dto.AmountDto;
import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.dto.TransferDto;
import com.BankingApplication.entity.Account;
import com.BankingApplication.service.AccountService;

@RestController
@RequestMapping("/api/account")
public class AccountController {

	@Autowired
	private AccountService accountService;

	/* --- create account --- */
	@PostMapping
	public ResponseEntity<ResponseStructure<Account>> createAccount(@RequestBody Account account) {

		return accountService.createAccount(account);
	}

	/* --- get all accounts --- */
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Account>>> getAllAccount() {
		return accountService.getAllAccount();
	}

	/* --- get account by id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Account>> getAccountById(@PathVariable Integer id) {
		return accountService.getAccountById(id);
	}

	/* --- delete account --- */
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteAccount(@PathVariable Integer id) {
		return accountService.deleteAccount(id);
	}

	/* --- get accounts by bank --- */
	@GetMapping("/bank/{id}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByBank(@PathVariable Integer id) {
		return accountService.getAccountsByBank(id);
	}

	/* --- get accounts by account type --- */
	@GetMapping("accountType/{accountType}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByAccountType(
			@PathVariable AccountType accountType) {

		return accountService.getAccountsByAccountType(accountType);
	}

	/* --- get accounts by balance greater than value --- */
	@GetMapping("/balance/{balance}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByBalanceGreaterThanValue(
			@PathVariable Double balance) {

		return accountService.getAccountsByBalanceGreaterThanValue(balance);
	}

	/* --- get accounts by pagination --- */
	@GetMapping("/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Account>>> getAccountsByPagination(@PathVariable Integer pageNumber,
			@PathVariable Integer pageSize) {
		return accountService.getAccountsByPagination(pageNumber, pageSize);
	}

	/* --- Deposit money in account number --- */
	@PostMapping("credit/{accountNumber}")
	public ResponseEntity<ResponseStructure<Account>> depositMoneyInAccountNumber(@PathVariable Long accountNumber,
			@RequestBody AmountDto amount) {

		return accountService.depositMoneyInAccountNumber(accountNumber, amount);
	}

	/* --- Withdraw money from bank account --- */
	@PostMapping("debit/{accountNumber}")
	public ResponseEntity<ResponseStructure<Account>> withdrawMoneyFromAccount(@PathVariable Long accountNumber,
			@RequestBody AmountDto amount) {

		return accountService.withdrawMoneyFromAccount(accountNumber, amount);
	}

	/* --- transfer money --- */
	@PostMapping("/transfer")
	public ResponseEntity<ResponseStructure<Account>> transferMoney(@RequestBody TransferDto transferDto) {

		return accountService.transferMoney(transferDto);
	}
}
