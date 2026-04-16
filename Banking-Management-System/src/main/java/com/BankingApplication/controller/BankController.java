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
import com.BankingApplication.dto.ResponseStructure;
import com.BankingApplication.entity.Bank;
import com.BankingApplication.service.BankService;

@RestController
@RequestMapping("/api/bank")
public class BankController{
	
	@Autowired
	private BankService bankService;
	
	/* ----  Save a Bank  ----*/
	@PostMapping
	public ResponseEntity<ResponseStructure<Bank>> saveBank(@RequestBody Bank bank){
		
		return bankService.saveBank(bank);
	}
	
	/* --- Get all bank ---*/
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Bank>>> findAll(){
		
		return bankService.findAll();
	}
	
	/* --- Get bank by ID ---*/
	@GetMapping("{id}")
	public ResponseEntity<ResponseStructure<Bank>> getBankById(@PathVariable Integer id){
		
		return bankService.getBankById(id);
	}
	
	/* --- delete bank ---*/
	@DeleteMapping("{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBank(@PathVariable Integer id){
		
		return bankService.deleteBank(id);
	
	}
	
	/* --- Get bank by pagination  ---*/
	@GetMapping("/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Bank>>> getBankByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		
		return bankService.getBankByPaginationAndSorting(pageNumber,pageSize,field);
	}
	/* --- get bank by IFSC code ---*/
	@GetMapping("/ifsc/{ifscCode}")
	public ResponseEntity<ResponseStructure<Bank>> getBankByIfscCode(@PathVariable String ifscCode){
		
		return bankService.getBankByIfscCode(ifscCode);
     }
	
	/* --- get  bank by address id ---*/
	@GetMapping("/address/{id}")
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByAddressId(@PathVariable Integer id){ 
	
		return bankService.getBankByAddressId(id);
	}
	
	/* --- get bank by city ---*/
	@GetMapping("/city/{city}")
	public ResponseEntity<ResponseStructure<List<Bank>>> getBanksByCity(@PathVariable String city){
		
		return bankService.getBanksByCity(city);
	}

	/* --- get bank by contact number --- */
	@GetMapping("/contactNumber/{contactNumber}")
	public ResponseEntity<ResponseStructure<Bank>> getBankByContactNumber(@PathVariable Long contactNumber){
	
		return bankService.getBankByContactNumber(contactNumber);
	}
}
