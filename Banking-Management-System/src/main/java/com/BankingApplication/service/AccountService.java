package com.BankingApplication.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.BankingApplication.dto.AccountType;
import com.BankingApplication.dto.AmountDto;
import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.dto.TransferDto;
import com.BankingApplication.entity.Account;
import com.BankingApplication.entity.Bank;
import com.BankingApplication.exception.AccountDataNotFoundException;
import com.BankingApplication.exception.BankDataNotFoundException;
import com.BankingApplication.repository.AccountRepository;
import com.BankingApplication.repository.BankRepository;

@Service
public class AccountService {
	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private BankRepository bankRepository;

	/* --- create account --- */
	public ResponseEntity<ResponseStructure<Account>> createAccount(Account account) {
		ResponseStructure<Account> response = new ResponseStructure<Account>();

		Optional<Bank> opt = bankRepository.findById(account.getBank().getBankId());

		if (account.getBank() != null && opt.isPresent()) {

			Optional<Bank> optional = bankRepository.findById(account.getBank().getBankId());

			if (optional.isPresent()) {
				Bank bank = optional.get();
				account.setBank(bank);
			}
            /* --- checking account number is exists or not ---*/
			Boolean accountNo = accountRepository.existsByAccountNumber(account.getAccountNumber());
			if (accountNo != true) {
				response.setStatusCode(HttpStatus.CREATED.value());
				response.setMessage("Bank saved successfully in Database");
				response.setData(accountRepository.save(account));

				return new ResponseEntity<ResponseStructure<Account>>(response, HttpStatus.CREATED);
			} else
				throw new DataIntegrityViolationException("Account no must Be Unique");
		}

		else
			throw new BankDataNotFoundException("Bank id must be present to create a account");
	}

	/* --- get all accounts --- */
	public ResponseEntity<ResponseStructure<List<Account>>> getAllAccount() {

		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();
		List<Account> accounts = accountRepository.findAll();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All accounts data retrieved successfully");
		response.setData(accounts);

		return new ResponseEntity<ResponseStructure<List<Account>>>(response, HttpStatus.OK);
	}

	/* --- get account by id --- */
	public ResponseEntity<ResponseStructure<Account>> getAccountById(Integer id) {

		ResponseStructure<Account> response = new ResponseStructure<Account>();

		Optional<Account> opt = accountRepository.findById(id);
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account with id " + id + " retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Account>>(response, HttpStatus.OK);
		} else
			throw new AccountDataNotFoundException("Account with: " + id + " not found in Database");
	}

	/* --- delete account --- */
	public ResponseEntity<ResponseStructure<String>> deleteAccount(Integer id) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Account> opt = accountRepository.findById(id);

		if (opt.get().getBalance() == null) {
			if (opt.isPresent()) {
				accountRepository.delete(opt.get());
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Account data with account id:" + id + " deleted successfully");
				response.setData("success");
				return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
			} else
				throw new AccountDataNotFoundException("Account data with account id:" + id + " not found in Database");
		} else
			throw new DataIntegrityViolationException("Account balance must be zero to delete account");

	}

	/* --- get accounts by bank --- */
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByBank(Integer id) {

		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();

		List<Account> accounts = accountRepository.getAccountsByBank(id);

		if (!accounts.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Accounts By bank retrieved successfully");
			response.setData(accounts);

			return new ResponseEntity<ResponseStructure<List<Account>>>(response, HttpStatus.OK);
		} else
			throw new AccountDataNotFoundException("Account is not present in bank");
	}

	/* --- get accounts by account type --- */
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByAccountType(AccountType accountType) {

		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();

		List<Account> accounts = accountRepository.getAccountsByAccountType(accountType);

		if (!accounts.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Accounts By account type: " + accountType + " retrieved successfully");
			response.setData(accounts);

			return new ResponseEntity<ResponseStructure<List<Account>>>(response, HttpStatus.OK);
		} else
			throw new AccountDataNotFoundException(
					"Accounts By account type: " + accountType + " is not present in database");
	}

	/* --- get accounts by balance greater than value --- */
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountsByBalanceGreaterThanValue(Double balance) {
		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();

		List<Account> accounts = accountRepository.getAccountByBalanceGreaterThanValue(balance);

		if (!accounts.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Accounts with balance greater than balance: " + balance + " retrieved successfully");
			response.setData(accounts);

			return new ResponseEntity<ResponseStructure<List<Account>>>(response, HttpStatus.OK);
		} else
			throw new AccountDataNotFoundException(
					"Accounts with balance greater than balance : " + balance + " is not present in database");
	}

	/* --- get accounts by pagination --- */
	public ResponseEntity<ResponseStructure<Page<Account>>> getAccountsByPagination(Integer pageNumber,
			Integer pageSize) {

		ResponseStructure<Page<Account>> response = new ResponseStructure<Page<Account>>();

		Page<Account> pAccounts = accountRepository.findAll(PageRequest.of(pageNumber, pageSize));

		if (!pAccounts.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Pagination is completed for Accounts ");
			response.setData(pAccounts);

			return new ResponseEntity<ResponseStructure<Page<Account>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("No accountsis  present in database");

	}

	/* --- Deposit money in account number --- */
	public ResponseEntity<ResponseStructure<Account>> depositMoneyInAccountNumber(Long accountNumber,
			AmountDto amount) {

		ResponseStructure<Account> response = new ResponseStructure<Account>();

		Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);

		if (account.isPresent()) {
			if (amount.getAmount() > 0) {
				Double balance = account.get().getBalance();
				account.get().setBalance(balance + amount.getAmount());
				response.setStatusCode(HttpStatus.CREATED.value());
				response.setData(accountRepository.save(account.get()));
				response.setMessage(
						amount.getAmount() + " Rs Amount is deposited in account number:" + accountNumber + " .");

				return new ResponseEntity<ResponseStructure<Account>>(response, HttpStatus.CREATED);
			} else
				throw new RuntimeException("Balance must be greater than zero");
		} else
			throw new AccountDataNotFoundException("Account not found in database");
	}

	/* --- Withdraw money from bank account --- */
	public ResponseEntity<ResponseStructure<Account>> withdrawMoneyFromAccount(Long accountNumber, AmountDto amount) {

		ResponseStructure<Account> response = new ResponseStructure<Account>();

		Optional<Account> opt = accountRepository.findByAccountNumber(accountNumber);

		Double balance = opt.get().getBalance();

		if (opt.isPresent()) {
			if (amount.getAmount() > 0 && balance > amount.getAmount()) {

				opt.get().setBalance(balance - amount.getAmount());
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage(amount.getAmount() + " Rs Amount is deducted from account number:" + accountNumber
						+ " and current balance in your account is:" + opt.get().getBalance() + " Rs");
				response.setData(accountRepository.save(opt.get()));

				return new ResponseEntity<ResponseStructure<Account>>(response, HttpStatus.OK);
			} else
				throw new RuntimeException("withdrawal amount is always than current bank balance");
		} else
			throw new AccountDataNotFoundException("Account not found in database");
	}

	/* --- transfer money --- */
	public ResponseEntity<ResponseStructure<Account>> transferMoney(TransferDto transferDto) {

		ResponseStructure<Account> response = new ResponseStructure<Account>();
		Long senderAccountNum = transferDto.getSenderAccountNum();
		Long recieverAccountNum = transferDto.getRecieverAccountNum();
		Double amount = transferDto.getAmount();

		Optional<Account> optReciever = accountRepository.findByAccountNumber(recieverAccountNum);
		Optional<Account> optSender = accountRepository.findByAccountNumber(senderAccountNum);

		if (optSender.isPresent()) {
			if (optReciever.isPresent()
					&& (!optReciever.get().getAccountNumber().equals(optSender.get().getAccountNumber()))) {

				Double senderBalance = optSender.get().getBalance();
				Double recieverBalance = optReciever.get().getBalance();

				if (transferDto.getAmount() > 0 && senderBalance > transferDto.getAmount()) {

					optSender.get().setBalance(senderBalance - transferDto.getAmount());
					optReciever.get().setBalance(recieverBalance + transferDto.getAmount());

					accountRepository.save(optSender.get());
					accountRepository.save(optReciever.get());

					response.setStatusCode(HttpStatus.OK.value());
					response.setMessage(transferDto.getAmount() + " Rs is transferred from sender account: "
							+ optSender.get().getAccountNumber() + " to reciever account:"
							+ optReciever.get().getAccountNumber());
					response.setData(optSender.get());
					return new ResponseEntity<ResponseStructure<Account>>(response, HttpStatus.OK);
				} else
					throw new RuntimeException("Sender balance should always greater than transferrable amount");
			} else
				throw new AccountDataNotFoundException(
						"Reciever account is not found in database Or sender and reciever account is same");
		} else
			throw new AccountDataNotFoundException("Sender account is not found in database");
	}

}
