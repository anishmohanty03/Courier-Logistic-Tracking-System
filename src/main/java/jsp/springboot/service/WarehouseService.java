package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Shipment;
import jsp.springboot.entity.Warehouse;
import jsp.springboot.enums.ShipmentStatus;
import jsp.springboot.exception.ActiveShipmentExistsException;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.WarehouseRepository;

@Service
public class WarehouseService {
	@Autowired
	private WarehouseRepository warehouseRepository;
	
	public ResponseEntity<ResponseStructure<Warehouse>> saveWarehouse(Warehouse warehouse){
		ResponseStructure<Warehouse> res=new ResponseStructure<>();
		Warehouse wh=warehouseRepository.save(warehouse);
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Warehouse Created");
		res.setData(wh);
		return new ResponseEntity<>(res,HttpStatus.CREATED);	
	}
	
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getAllWarehouse(Warehouse warehouse){
		ResponseStructure<List<Warehouse>> res=new ResponseStructure<>();
		List<Warehouse> wh=warehouseRepository.findAll();
		if(wh.isEmpty())
			throw new NoRecordFoundException("No Record Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Warehouse Details");
			res.setData(wh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Warehouse>> getById(Integer id){
		ResponseStructure<Warehouse> res=new ResponseStructure<>();
		Optional<Warehouse> opt=warehouseRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("Data Available");
			res.setData(opt.get());
		}
		else {
			throw new IdNotFoundException("id not found");
		}
		return new ResponseEntity<>(res,HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getByLocation(String location){
		ResponseStructure<List<Warehouse>> res=new ResponseStructure<>();
		List<Warehouse> wh=warehouseRepository.getByLocation(location);
		if(wh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Warehouse Details Based on the location");
			res.setData(wh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Warehouse>>> getByCapacityGreaterThan(Integer capacity){
		ResponseStructure<List<Warehouse>> res=new ResponseStructure<>();
		List<Warehouse> wh=warehouseRepository.getByCapacityGreaterThan(capacity);
		if(wh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Warehouse greater than "+capacity);
			res.setData(wh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Warehouse>> updateWarehouse(Warehouse warehouse){
		ResponseStructure<Warehouse> res=new ResponseStructure<>();
		if(warehouse.getId()==null)
			throw new IdNotFoundException("Provide a Valid Id");
		Optional<Warehouse> opt=warehouseRepository.findById(warehouse.getId());
		if(opt.isPresent()) {
			Warehouse wh=warehouseRepository.save(warehouse);
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Updated");
			res.setData(wh);
		}
		else {
			throw new IdNotFoundException("Provide a Valid Id");
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Warehouse>> deleteWarehouse(Integer id){
		ResponseStructure<Warehouse> res=new ResponseStructure<>();
		Optional<Warehouse> opt=warehouseRepository.findById(id);
		if(opt.isPresent()) {
			Warehouse warehouse=opt.get();
			List<Shipment> shipments=warehouse.getShipment();
			if(shipments!=null) {
				for(int i=0;i<shipments.size();i++) {
					Shipment shipment=shipments.get(i);
					if(shipment.getShipmentStatus()==ShipmentStatus.CANCELLED ||
							shipment.getShipmentStatus()==ShipmentStatus.DELIVERED) {
					}
					else
						throw new ActiveShipmentExistsException("Cannot Delete Because of Active Shipment");
				}
			}
			warehouseRepository.delete(warehouse);
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Warehouse Deleted");
		res.setData(null);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}


}
