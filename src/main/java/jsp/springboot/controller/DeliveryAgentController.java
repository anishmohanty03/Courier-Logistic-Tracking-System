package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.DeliveryAgent;
import jsp.springboot.service.DeliveryAgentService;

@RequestMapping("/deliveryAgent")
@RestController
public class DeliveryAgentController {
	
	@Autowired
	private DeliveryAgentService deliveryAgentService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<DeliveryAgent>> save(@Valid @RequestBody DeliveryAgent deliverAgent){
		return deliveryAgentService.save(deliverAgent);
	}
	
	@GetMapping("/getAllAgent")
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getAllAgent(){
		return deliveryAgentService.getAllAgent();
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseStructure<DeliveryAgent>> getById(@PathVariable Integer id){
		return deliveryAgentService.getById(id);
	}
	
	@GetMapping("/vehicleNo/{vehicleNo}")
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByVehicleNo(@PathVariable Integer vehicleNo){
		return deliveryAgentService.getByVehicleNo(vehicleNo);
	}
	
	@GetMapping("/phone/{phone}")
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByContact(@PathVariable String phone){
		return deliveryAgentService.getByContact(phone);
	}
	
	@GetMapping("/rating/{rating}")
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByRatingGreaterThan(@PathVariable Integer rating){
		return deliveryAgentService.getByRatingGreaterThan(rating);	
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<DeliveryAgent>> updateAgent(@RequestBody DeliveryAgent deliveryAgent){
		return deliveryAgentService.updateAgent(deliveryAgent);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<ResponseStructure<DeliveryAgent>> deleteAgent(@PathVariable Integer id){
		return deliveryAgentService.deleteAgent(id);
	}
	
	@PatchMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<DeliveryAgent>>
	updateAvailability(@PathVariable Integer id,@RequestBody DeliveryAgent deliveryAgent){
		return deliveryAgentService.updateAvailability(id,deliveryAgent);
	}

}
