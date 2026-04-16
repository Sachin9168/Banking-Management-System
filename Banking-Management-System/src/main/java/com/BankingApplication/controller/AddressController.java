package com.BankingApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.entity.Address;
import com.BankingApplication.service.AddressService;

@RestController
@RequestMapping("/api/address")
public class AddressController {

	@Autowired
	private AddressService addressService;

	/* --- get address by id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Address>> getAddressById(@PathVariable Integer id) {
		return addressService.getAddressById(id);

	}

	/* --- update address of bank --- */
	@PutMapping
	public ResponseEntity<ResponseStructure<String>> updateAddress(@RequestBody Address address) {
		return addressService.updateAddress(address);
	}

	/* --- delete address --- */
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteAddress(@PathVariable Integer id) {
		return addressService.deleteAddress(id);
	}

	/* --- get address by bank --- */
	@GetMapping("/bank/{id}")
	public ResponseEntity<ResponseStructure<Address>> getAddressByBank(@PathVariable Integer id) {
		return addressService.getAddressByBank(id);
	}

	/* --- get address by city --- */
	@GetMapping("/city/{city}")
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(@PathVariable String city) {
		return addressService.getAddressByCity(city);
	}

	/* --- get address by state and city --- */
	@GetMapping("/state/city/{state}/{city}")
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByStateAndCity(@PathVariable String state,
			@PathVariable String city) {

		return addressService.getAddressByStateAndCity(state, city);
	}

}
