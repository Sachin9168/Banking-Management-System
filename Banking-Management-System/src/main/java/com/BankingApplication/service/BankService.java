package com.BankingApplication.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.entity.Account;
import com.BankingApplication.entity.Bank;
import com.BankingApplication.exception.AddressDataNotFoundException;
import com.BankingApplication.exception.BankDataNotFoundException;
import com.BankingApplication.repository.BankRepository;

@Service
public class BankService {
	@Autowired
	private BankRepository bankRepository;

	/* ---- Save a Bank ---- */
	public ResponseEntity<ResponseStructure<Bank>> saveBank(Bank bank) {
		Long cNo = bank.getContactNumber();
		Integer pinCode = bank.getAddress().getPinCode();
		int countContactNo = String.valueOf(cNo).length();
		int countPinCode = String.valueOf(pinCode).length();

		ResponseStructure<Bank> response = new ResponseStructure<Bank>();
		if (bank.getAddress() != null) {
			/* -- checking bank exists by contact number or not ---*/
			Boolean contactNo = bankRepository.existsByContactNumber(bank.getContactNumber());
			/* -- checking bank exists by ifsc or not ---*/
			Boolean ifsc = bankRepository.existsByIfscCode(bank.getIfscCode());

			if (ifsc != true && countContactNo == 10 && contactNo != true && countPinCode == 6) {
				response.setStatusCode(HttpStatus.CREATED.value());
				response.setMessage("Bank saved successfully in Database");
				response.setData(bankRepository.save(bank));

				return new ResponseEntity<ResponseStructure<Bank>>(response, HttpStatus.CREATED);
			} else
				throw new DataIntegrityViolationException("IFSC Code must be unique");
		} else
			throw new AddressDataNotFoundException("address details must be passed to register a Bank");

	}

	/* --- Get all bank --- */
	public ResponseEntity<ResponseStructure<List<Bank>>> findAll() {

		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();
		List<Bank> banks = bankRepository.findAll();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All bank data retrieved successfully");
		response.setData(banks);

		return new ResponseEntity<ResponseStructure<List<Bank>>>(response, HttpStatus.OK);
	}

	/* --- Get bank by ID --- */
	public ResponseEntity<ResponseStructure<Bank>> getBankById(Integer id) {

		ResponseStructure<Bank> response = new ResponseStructure<Bank>();

		Optional<Bank> opt = bankRepository.findById(id);
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record with Bankid:" + id + " retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Bank>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("bank record with BankId:" + id + " not found in Database");

	}

	/* --- delete bank --- */
	public ResponseEntity<ResponseStructure<String>> deleteBank(Integer id) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Bank> opt = bankRepository.findById(id);
		List<Account> account = opt.get().getAccount();
		if (account == null) {
			if (opt.isPresent()) {
				bankRepository.delete(opt.get());
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Bank data with Bankid:" + id + " deleted successfully");
				response.setData("success");
				return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
			} else
				throw new BankDataNotFoundException("bank record with BankId:" + id + " not found in Database");
		} else
			throw new DataIntegrityViolationException("First delete's all the account present in bank");
	}

	/* --- Get bank by pagination --- */
	public ResponseEntity<ResponseStructure<Page<Bank>>> getBankByPaginationAndSorting(Integer pageNumber,
			Integer pageSize, String field) {

		ResponseStructure<Page<Bank>> response = new ResponseStructure<Page<Bank>>();

		Page<Bank> psBanks = bankRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));

		if (!psBanks.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record is Paginated and Sorted in ascending order ");
			response.setData(psBanks);

			return new ResponseEntity<ResponseStructure<Page<Bank>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("Bank record is not present in database");

	}

	/* --- get bank by IFSC code --- */
	public ResponseEntity<ResponseStructure<Bank>> getBankByIfscCode(String ifscCode) {

		ResponseStructure<Bank> response = new ResponseStructure<Bank>();

		Bank bank = bankRepository.getBankByIfscCode(ifscCode);

		if (bank != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record with ifsc code:" + ifscCode + " is retrieved successfully");
			response.setData(bank);

			return new ResponseEntity<ResponseStructure<Bank>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException(
					"Bank Record with ifsc code:" + ifscCode + " is not present in database");

	}

	/* --- get bank by address id --- */
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByAddressId(Integer id) {

		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();

		List<Bank> banks = bankRepository.getBanksByAddressId(id);

		if (!banks.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record with address id:" + id + " is retrieved successfully");
			response.setData(banks);

			return new ResponseEntity<ResponseStructure<List<Bank>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("Bank Record with address id:" + id + " is not present in database");
	}

	/* --- get bank by city --- */
	public ResponseEntity<ResponseStructure<List<Bank>>> getBanksByCity(String city) {

		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();

		List<Bank> banks = bankRepository.getsBankByCity(city);

		if (!banks.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record with city:" + city + " is retrieved successfully");
			response.setData(banks);

			return new ResponseEntity<ResponseStructure<List<Bank>>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException("Bank Record with city:" + city + " is not present in database");
	}

	/* --- get bank by contact number --- */
	public ResponseEntity<ResponseStructure<Bank>> getBankByContactNumber(Long contactNumber) {

		ResponseStructure<Bank> response = new ResponseStructure<Bank>();

		Bank bank = bankRepository.getBankByContactNumber(contactNumber);

		if (bank != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank Record with contact number:" + contactNumber + " is retrieved successfully");
			response.setData(bank);

			return new ResponseEntity<ResponseStructure<Bank>>(response, HttpStatus.OK);
		} else
			throw new BankDataNotFoundException(
					"Bank Record with contact number:" + contactNumber + " is not present in database");
	}

}
