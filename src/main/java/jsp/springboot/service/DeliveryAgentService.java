package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.DeliveryAgent;
import jsp.springboot.entity.Shipment;
import jsp.springboot.enums.ShipmentStatus;
import jsp.springboot.exception.ActiveShipmentExistsException;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.DeliveryAgentRepository;

@Service
public class DeliveryAgentService {
	
	@Autowired
	private DeliveryAgentRepository deliveryAgentRepository;
	
	public ResponseEntity<ResponseStructure<DeliveryAgent>> save(DeliveryAgent deliveryAgent){
		ResponseStructure<DeliveryAgent> res=new ResponseStructure<>();
		DeliveryAgent da=deliveryAgentRepository.save(deliveryAgent);
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Delivery Agent Created");
		res.setData(da);
		return new ResponseEntity<>(res,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getAllAgent(){
		ResponseStructure<List<DeliveryAgent>> res=new ResponseStructure<>();
		List<DeliveryAgent> da=deliveryAgentRepository.findAll();
		if(da.isEmpty())
			throw new NoRecordFoundException("No Delivery Agents are prsent");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Details of All Delivery Agent");
			res.setData(da);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<DeliveryAgent>> getById(Integer id){
		ResponseStructure<DeliveryAgent> res=new ResponseStructure<>();
		Optional<DeliveryAgent> opt=deliveryAgentRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Delivery Agent Based on Id");
			res.setData(opt.get());
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByVehicleNo(Integer vehicleNo){
		ResponseStructure<List<DeliveryAgent>> res=new ResponseStructure<>();
		List<DeliveryAgent> da=deliveryAgentRepository.getByVehicleNo(vehicleNo);
		if(da.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Details of Delivery Agent based on Vehicle No");
			res.setData(da);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);	
	}
	
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByContact(@PathVariable String phone){
		ResponseStructure<List<DeliveryAgent>> res=new ResponseStructure<>();
		List<DeliveryAgent> da=deliveryAgentRepository.getByContact(phone);
		if(da.isEmpty())
			throw new NoRecordFoundException("No Record Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Details of Delivery Agent Based on Phone No.");
			res.setData(da);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<DeliveryAgent>>> getByRatingGreaterThan(Integer rating){
		ResponseStructure<List<DeliveryAgent>> res=new ResponseStructure<>();
		List<DeliveryAgent> da=deliveryAgentRepository.getByRatingGreaterThan(rating);
		if(da.isEmpty())
			throw new NoRecordFoundException("No Record Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Details of Delivery Agent Based on Rating Greater Than "+ rating);
			res.setData(da);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<DeliveryAgent>> updateAgent(DeliveryAgent deliveryAgent){
		ResponseStructure<DeliveryAgent> res=new ResponseStructure<>();
		if(deliveryAgent.getId()==null)
			throw new IdNotFoundException("Provide a valid id");
		Optional<DeliveryAgent> opt=deliveryAgentRepository.findById(deliveryAgent.getId());
		if(opt.isPresent()) {
			DeliveryAgent da=deliveryAgentRepository.save(deliveryAgent);
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("UPDATED");
			res.setData(da);
		}
		else
			throw new IdNotFoundException("Provided Id is Not Present");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<DeliveryAgent>> deleteAgent(Integer id){
		ResponseStructure<DeliveryAgent> res=new ResponseStructure<>();
		Optional<DeliveryAgent> opt=deliveryAgentRepository.findById(id);
		if(opt.isPresent()) {
			DeliveryAgent deliveryAgent=opt.get();
			List<Shipment> shipments=deliveryAgent.getShipment();
			for(int i=0;i<shipments.size();i++) {
				Shipment shipment=shipments.get(i);
				if(shipment.getShipmentStatus()==ShipmentStatus.CANCELLED ||
						shipment.getShipmentStatus()==ShipmentStatus.DELIVERED) {
				}
				else
					throw new ActiveShipmentExistsException("Shipment Cannot be Deleted Because of Active Shipment");					
			}
			deliveryAgentRepository.delete(deliveryAgent);
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Agent Deleted");
		res.setData(null);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<DeliveryAgent>> updateAvailability(Integer id,DeliveryAgent deliveryAgent){
		ResponseStructure<DeliveryAgent> res=new ResponseStructure<>();
		Optional<DeliveryAgent> opt=deliveryAgentRepository.findById(id);
		if(opt.isPresent()) {
			DeliveryAgent da=opt.get();
			if(deliveryAgent.getAvailabilityStatus()!=null) {
				da.setAvailabilityStatus(deliveryAgent.getAvailabilityStatus());
				DeliveryAgent db=deliveryAgentRepository.save(da);
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Agent Availability Status Updated");
				res.setData(db);
			}
		}
		else
			throw new IdNotFoundException("Provide a valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}

}
