package com.BankingApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.BankingApplication.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {

	/* --- get address by bank --- */
	@Query("Select b.address from Bank b where b.bankId=?1")
	Address getAddressByBank(Integer id);

	/* --- get address by city --- */
	@Query("Select a from Address a where a.city =?1")
	List<Address> getAddressByCity(String city);

	/* --- get address by city and state --- */
	@Query("Select a from Address a where a.state=?1 and a.city=?2")
	List<Address> getAddressByCityAndState(String state, String city);
}
