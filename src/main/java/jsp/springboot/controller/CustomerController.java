package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Customer;
import jsp.springboot.service.CustomerService;

@RequestMapping("/customer")
@RestController
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@Valid @RequestBody Customer customer){
		return customerService.saveCustomer(customer);
	}
	
	@GetMapping("/allRecords")
	public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomer(Customer customer){
		return customerService.getAllCustomer(customer);
	}
	
	@GetMapping("recordById/{id}")
	public ResponseEntity<ResponseStructure<Customer>> getById(@PathVariable Integer id){
		return customerService.getById(id);
	}
	
	@GetMapping("/recordByEmail/{email}")
	public ResponseEntity<ResponseStructure<List<Customer>>> getByEmail(@Valid @PathVariable String email){
		return customerService.getByEmail(email);		
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Customer>> updateCustomer(@Valid @RequestBody Customer customer){
		return customerService.updateCustomer(customer);		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(@PathVariable Integer id){
		return customerService.deleteCustomer(id);
	}
	
	@GetMapping("/phone/{phone}")
	public ResponseEntity<ResponseStructure<List<Customer>>> getByContact(@Valid @PathVariable String phone){
		return customerService.getByContact(phone);
	}
	
	@GetMapping("/paginationAndSorting/{pageNum}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Customer>>> 
	getCustomerByPaginationAndSorting(@PathVariable int pageNum,@PathVariable int pageSize,@PathVariable String fieldName){
		return customerService.getCustomerByPaginationAndSorting(pageNum,pageSize,fieldName);
	}

}
