package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import jsp.springboot.entity.Warehouse;
import jsp.springboot.service.WarehouseService;

@RequestMapping("/warehouse")
@RestController
public class WarehouseController {
	@Autowired
	private WarehouseService warehouseService;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Warehouse>> saveWarehouse(@Valid @RequestBody Warehouse warehouse){
		return warehouseService.saveWarehouse(warehouse);
	}
	
	@GetMapping("/allWarehouse")
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getAllWarehouse(@RequestBody Warehouse warehouse){
		return warehouseService.getAllWarehouse(warehouse);
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseStructure<Warehouse>> getById(@PathVariable Integer id){
		return warehouseService.getById(id);
	}
	
	@GetMapping("/location/{location}")
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getByLocation(@PathVariable String location){
		return warehouseService.getByLocation(location);
	}
	
	@GetMapping("/capacity/{capacity}")
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getByCapacityGreaterThan(@PathVariable Integer capacity){
		return warehouseService.getByCapacityGreaterThan(capacity);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Warehouse>> updateWarehouse(@RequestBody Warehouse warehouse){
		return warehouseService.updateWarehouse(warehouse);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Warehouse>> deleteWarehouse(@PathVariable Integer id){
		return warehouseService.deleteWarehouse(id);
	}

}
