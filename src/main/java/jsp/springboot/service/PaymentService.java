package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Payment;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.PaymentRepository;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		ResponseStructure<List<Payment>> res=new ResponseStructure<>();
		List<Payment> p=paymentRepository.findAll();
		if(p.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("All Payment Records");
			res.setData(p);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getAllPayment(Integer id){
		ResponseStructure<Payment> res=new ResponseStructure<>();
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Records Based on id");
			res.setData(opt.get());
		}
		else 
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Integer id,Payment payment){
		ResponseStructure<Payment> res=new ResponseStructure<>();
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			Payment p=opt.get();
			if(p.getPaymentStatus()!=null) {
				p.setPaymentStatus(payment.getPaymentStatus());
			}
			Payment pa=paymentRepository.save(p);
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Payment Status Updated");
			res.setData(pa);
		}
		else
			throw new IdNotFoundException("Provide a Valid id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> deletePayment(Integer id){
		ResponseStructure<Payment> res=new ResponseStructure<>();
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			paymentRepository.delete(opt.get());
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Deleted");
			res.setData(null);
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
		
	}

}
