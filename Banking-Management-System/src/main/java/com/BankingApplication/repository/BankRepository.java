package com.BankingApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.BankingApplication.entity.Bank;

@Repository
public interface BankRepository extends JpaRepository<Bank, Integer> {

	/* --- get bank by ifsc code --- */
	@Query("Select b from Bank b where b.ifscCode=?1")
	Bank getBankByIfscCode(String ifscCode);

	/* --- get banks by address id --- */
	@Query("Select b from Bank b where b.address.addressId=?1")
	List<Bank> getBanksByAddressId(Integer id);

	/* --- get banks by city --- */
	@Query("Select b from Bank b where b.address.city=?1")
	List<Bank> getsBankByCity(String city);

	/* --- get bank by contact number --- */
	@Query("Select b from Bank b where b.contactNumber=?1")
	Bank getBankByContactNumber(Long contactNumber);

	/* --- check bank by ifsc code --- */
	Boolean existsByIfscCode(String ifscCode);

	/* --- check bank by contact number --- */
	Boolean existsByContactNumber(Long contactNumber);
}
