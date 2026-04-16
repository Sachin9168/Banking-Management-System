package com.BankingApplication.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.entity.Address;
import com.BankingApplication.exception.AccountDataNotFoundException;
import com.BankingApplication.exception.AddressDataNotFoundException;
import com.BankingApplication.exception.BankDataNotFoundException;
import com.BankingApplication.repository.AddressRepository;

@Service
public class AddressService {
	@Autowired
	private AddressRepository addressRepository;

	/* --- get address by id --- */
	public ResponseEntity<ResponseStructure<Address>> getAddressById(Integer id) {
		ResponseStructure<Address> response = new ResponseStructure<Address>();

		Optional<Address> opt = addressRepository.findById(id);
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Address with id " + id + " retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Address>>(response, HttpStatus.OK);
		} else
			throw new AddressDataNotFoundException("Address with: " + id + " not found in Database");
	}

	/* --- update address of bank --- */
	public ResponseEntity<ResponseStructure<String>> updateAddress(Address address) {
		if (address.getAddressId() == null)
			throw new AddressDataNotFoundException("address id must be passed to update a record");

		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Address> opt = addressRepository.findById(address.getAddressId());
		if (opt.isPresent()) {
			addressRepository.save(address);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Address  record updated succesfully");
			response.setData("sucess");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new AddressDataNotFoundException(
					"Address with: " + address.getAddressId() + " not found in Database");
	}

	/* --- delete address --- */
	public ResponseEntity<ResponseStructure<String>> deleteAddress(Integer id) {
		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Address> opt = addressRepository.findById(id);
		if (opt.isPresent()) {
			addressRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account data with account id:" + id + " deleted successfully");
			response.setData("success");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new AccountDataNotFoundException("Account data with account id:" + id + " not found in Database");
	}

	/* --- get address by bank --- */
	public ResponseEntity<ResponseStructure<Address>> getAddressByBank(Integer id) {
		ResponseStructure<Address> response = new ResponseStructure<Address>();

		Address address = addressRepository.getAddressByBank(id);

		if (address != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Address By bank retrieved successfully");
			response.setData(address);

			return new ResponseEntity<ResponseStructure<Address>>(response, HttpStatus.OK);
		} else
			throw new AddressDataNotFoundException("Address is not present for bank in database");
	}

	/* --- get address by city --- */
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(String city) {
		ResponseStructure<List<Address>> response = new ResponseStructure<List<Address>>();

		List<Address> address = addressRepository.getAddressByCity(city);

		if (!address.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Address of bank for city:" + city + " is retrieved successfully");
			response.setData(address);

			return new ResponseEntity<ResponseStructure<List<Address>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("Address of bank for  city:" + city + " is not present in database");
	}

	/* --- get address by state and city --- */
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByStateAndCity(String state, String city) {
		ResponseStructure<List<Address>> response = new ResponseStructure<List<Address>>();

		List<Address> address = addressRepository.getAddressByCityAndState(state, city);

		if (!address.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage(
					"Address of bank for State:" + state + "and city: " + city + " is retrieved successfully");
			response.setData(address);

			return new ResponseEntity<ResponseStructure<List<Address>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("Bank Record with city:" + city + " is not present in database");
	}
}
