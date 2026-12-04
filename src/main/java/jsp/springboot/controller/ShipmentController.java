package jsp.springboot.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Shipment;
import jsp.springboot.service.ShipmentService;

@RequestMapping("/shipment")
@RestController
public class ShipmentController {
	
	@Autowired
	private ShipmentService shipmentService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Shipment>> save(@RequestBody Shipment shipment){
		return shipmentService.save(shipment);
	}
	
	@GetMapping("/allShipment")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getAllShipment(){
		return shipmentService.getAllShipment();
	}
	
	@GetMapping("/getId/{id}")
	public ResponseEntity<ResponseStructure<Shipment>> getById(@PathVariable Integer id){
		return shipmentService.getById(id);
	}
	
	@GetMapping("/trackingNo/{trackingNo}")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByTrackingNo(@PathVariable Integer trackingNo){
		return shipmentService.getByTrackingNo(trackingNo);
	}
	
	@PatchMapping("/status/{id}")
	public ResponseEntity<ResponseStructure<Shipment>>
	updateStatus(@PathVariable Integer id,@RequestBody Shipment shipment){
		return shipmentService.updateStatus(id,shipment);		
	}
	
	@PatchMapping("/assignAgent/{shipmentId}/{deliveryAgentId}")
	public ResponseEntity<ResponseStructure<Shipment>>
	assignAgent(@PathVariable Integer shipmentId,@PathVariable Integer deliveryAgentId){
		return shipmentService.assignAgent(shipmentId,deliveryAgentId);
	}
	
	@PatchMapping("/assignWarehouse/{shipmentId}/{warehouseId}")
	public ResponseEntity<ResponseStructure<Shipment>>
	assignWarehouse(@PathVariable Integer shipmentId,@PathVariable Integer warehouseId){
		return shipmentService.assignWarehouse(shipmentId,warehouseId);
	}
	
	@DeleteMapping("/deleteShipment/{id}")
	public ResponseEntity<ResponseStructure<Shipment>> deleteShipment(@PathVariable Integer id){
		return shipmentService.deleteShipment(id);
	}
	
	@GetMapping("/getCustomer/{customerId}")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByCustomer(@PathVariable Integer customerId){
		return shipmentService.getByCustomer(customerId);
	}
	
	@GetMapping("/getWarehouse/{warehouseId}")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByWarehouse(@PathVariable Integer warehouseId){
		return shipmentService.getByWarehouse(warehouseId);
	}
	
	@GetMapping("/getAgent/{agentId}")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByDeliveryAgent(@PathVariable Integer agentId){
		return shipmentService.getByDeliveryAgent(agentId);
	}
	
	@GetMapping("/getSourceAndDestination/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Shipment>>>
	getBySourceAndDestination(@PathVariable String source,@PathVariable String destination){
		return shipmentService.getBySourceAndDestination(source,destination);
	}
	
	@GetMapping("/deliveryDate/{deliveryDate}")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByDeliveryDate(@PathVariable LocalDate deliveryDate){
		return shipmentService.getByDeliveryDate(deliveryDate);
	}
	
	@GetMapping("/paginationAndSorting/{pageNum}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Shipment>>>
	getByPaginationAndSorting(@PathVariable int pageNum,@PathVariable int pageSize,@PathVariable String fieldName){
		return shipmentService.getByPaginationAndSorting(pageNum,pageSize,fieldName);
	}

}
