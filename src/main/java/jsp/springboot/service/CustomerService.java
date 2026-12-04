package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Customer;
import jsp.springboot.entity.Shipment;
import jsp.springboot.enums.ShipmentStatus;
import jsp.springboot.exception.ActiveShipmentExistsException;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepository;
	
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(Customer customer){
		ResponseStructure<Customer> res=new ResponseStructure<>();
		Customer cust=customerRepository.save(customer);
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("One Customer Created");
		res.setData(cust);
		return new ResponseEntity<>(res,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomer(Customer customer){
		ResponseStructure<List<Customer>> res=new ResponseStructure<>();
		List<Customer> cust=customerRepository.findAll();
		if(cust.isEmpty())
			throw new NoRecordFoundException("No Record Present");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Customer Details");
			res.setData(cust);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Customer>> getById(Integer id){
		ResponseStructure<Customer> res=new ResponseStructure<>();
		Optional<Customer> opt=customerRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Customer details by id");
			res.setData(opt.get());
		}
		else {
			throw new IdNotFoundException("Id does not exist");
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Customer>>> getByEmail(String email){
		ResponseStructure<List<Customer>> res=new ResponseStructure<>();
		List<Customer> customer=customerRepository.getByEmail(email);
		if(customer.isEmpty())
			throw new NoRecordFoundException("Record not found");
		else {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("customer details by email");
			res.setData(customer);
		}
		return new ResponseEntity<>(res,HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<Customer>> updateCustomer(Customer customer){
		ResponseStructure<Customer> res=new ResponseStructure<>();
		if(customer.getId()==null) 
			throw new IdNotFoundException("Id not found");
		Optional<Customer> opt=customerRepository.findById(customer.getId());
		if(opt.isPresent()) {
			Customer cust=customerRepository.save(customer);
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Updated");
			res.setData(cust);
		}
		else
			throw new NoRecordFoundException("Record not found");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(Integer id){
		ResponseStructure<Customer> res=new ResponseStructure<>();
		Optional<Customer> opt=customerRepository.findById(id);
		if(opt.isPresent()) {
			Customer customer=opt.get();
			List<Shipment> shipments=customer.getShipment();
			if(shipments!=null) {
				for(int i=0;i<shipments.size();i++) {
					Shipment shipment=shipments.get(i);
					if(shipment.getShipmentStatus()==ShipmentStatus.DELIVERED ||
							shipment.getShipmentStatus()==ShipmentStatus.CANCELLED) {
					}
					else
						throw new ActiveShipmentExistsException("Cannot Delete because of Active Shipment");
				}
			}
			customerRepository.delete(customer);
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Customer Deleted");
		res.setData(null);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Customer>>> getByContact(String phone){
		ResponseStructure<List<Customer>> res=new ResponseStructure<>();
		List<Customer> cust=customerRepository.getByContact(phone);
		if(cust.isEmpty())
			throw new NoRecordFoundException("Record not found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Contact No. Not Found");
			res.setData(cust);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Customer>>>
	getCustomerByPaginationAndSorting(int pageNum,int pageSize,String field){
		ResponseStructure<Page<Customer>> res=new ResponseStructure<>();
		Page<Customer> page=customerRepository.findAll(PageRequest.of(pageNum, pageSize,Sort.by(field).ascending()));
		if(page.isEmpty())
			throw new NoRecordFoundException("Record NotFound");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Pagination And Sorting Done");
			res.setData(page);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
		
	}

}
