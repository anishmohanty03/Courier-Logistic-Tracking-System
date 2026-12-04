package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Payment;
import jsp.springboot.service.PaymentService;

@RequestMapping("/payment")
@RestController
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	@GetMapping("/allPayment")
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		return paymentService.getAllPayment();
	}
	
	@GetMapping("/getId/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getById(@PathVariable Integer id){
		return paymentService.getAllPayment(id);
	}
	
	@PatchMapping("updateStatus/{id}")
	public ResponseEntity<ResponseStructure<Payment>>
	updatePaymentStatus(@PathVariable Integer id,@RequestBody Payment payment){
		return paymentService.updatePaymentStatus(id,payment);
	}
	
	@DeleteMapping("deleteRecord/{id}")
	public ResponseEntity<ResponseStructure<Payment>> deletePayment(@PathVariable Integer id){
		return paymentService.deletePayment(id);
	}

}
