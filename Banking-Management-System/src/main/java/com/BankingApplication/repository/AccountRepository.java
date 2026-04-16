package com.BankingApplication.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.BankingApplication.dto.AccountType;
import com.BankingApplication.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {

	Boolean existsByAccountNumber(Long accountNumber);

	/* --- Get accounts by bank --- */
	@Query("Select b.account from Bank b where b.bankId=?1")
	List<Account> getAccountsByBank(Integer id);

	/* --- get accounts by account type --- */
	@Query("Select a from Account a where a.accountType=?1")
	List<Account> getAccountsByAccountType(AccountType accountType);

	/* --- get accounts by balance greater than value --- */
	@Query("Select a from Account a where a.balance>=?1")
	List<Account> getAccountByBalanceGreaterThanValue(Double balance);

	/* --- find by account no --- */
	Optional<Account> findByAccountNumber(Long accountNumber);

}
