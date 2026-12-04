package jsp.springboot.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.Customer;
import jsp.springboot.entity.DeliveryAgent;
import jsp.springboot.entity.Shipment;
import jsp.springboot.entity.TrackingHistory;
import jsp.springboot.entity.Warehouse;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoAgentAvailableException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.CustomerRepository;
import jsp.springboot.repository.DeliveryAgentRepository;
import jsp.springboot.repository.ShipmentRepository;
import jsp.springboot.repository.WarehouseRepository;

@Service
public class ShipmentService {
	
	@Autowired
	private ShipmentRepository shipmentRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private WarehouseRepository warehouseRepository;
	
	@Autowired
	private DeliveryAgentRepository deliveryAgentRepository;
	
	public ResponseEntity<ResponseStructure<Shipment>> save(Shipment shipment){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		if(shipment.getCustomer()!=null) {
			Integer customerId=shipment.getCustomer().getId();
			Optional<Customer> optc=customerRepository.findById(customerId);
			if(optc.isPresent())
				shipment.setCustomer(optc.get());
			else
				throw new NoRecordFoundException("Record Not Found");
		}
		if(shipment.getWarehouse()!=null) {
			Integer warehouseId=shipment.getWarehouse().getId();
			Optional<Warehouse> optw=warehouseRepository.findById(warehouseId);
			if(optw.isPresent()) 
				shipment.setWarehouse(optw.get());
			else
				throw new NoRecordFoundException("Record Not Found");
		}
		if(shipment.getDeliveryAgent()!=null) {
			Integer agentId=shipment.getDeliveryAgent().getId();
			Optional<DeliveryAgent> opta=deliveryAgentRepository.findById(agentId);
			if(opta.isPresent())
				shipment.setDeliveryAgent(opta.get());
			else
				throw new NoRecordFoundException("Record Not Found Exception");
		}
		if(shipment.getPayment()!=null) {
			shipment.getPayment().setShipment(shipment);
		}
		if(shipment.getPackageEntity()!=null){
			shipment.getPackageEntity().setShipment(shipment);
		}
		if(shipment.getTrackingHistory()!=null) {
			for(TrackingHistory th:shipment.getTrackingHistory()) {
				th.setShipment(shipment);
			}
		}
		Shipment sh=shipmentRepository.save(shipment);
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Shipment Created");
		res.setData(sh);
		return new ResponseEntity<>(res,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getAllShipment(){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findAll();
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("All Shipment Records");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Shipment>> getById(Integer id){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		Optional<Shipment> opt=shipmentRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found Based On the Id: "+id);
			res.setData(opt.get());
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByTrackingNo(Integer trackingNo){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<List<Shipment>>();
		List<Shipment> sh=shipmentRepository.getByTrackingNo(trackingNo);
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found Based on Tracking No: "+trackingNo);
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Shipment>> updateStatus(Integer id,Shipment shipment){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		Optional<Shipment> opt=shipmentRepository.findById(id);
		if(opt.isPresent()) {
			Shipment sh=opt.get();
			if(shipment.getShipmentStatus()!=null) {
				sh.setShipmentStatus(shipment.getShipmentStatus());
			}
			shipmentRepository.save(sh);			
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipment Status Updated");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Shipment>> assignAgent(Integer shipmentId,Integer deliveryAgentId){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		Optional<Shipment>opts=shipmentRepository.findById(shipmentId);
		if(opts.isPresent()) {
			Shipment sh=opts.get();
			Optional<DeliveryAgent> optd=deliveryAgentRepository.findById(deliveryAgentId);
			if(optd.isPresent()) {
				DeliveryAgent da=optd.get();
				if(da.getAvailabilityStatus()==null || da.getAvailabilityStatus()==false) {
					throw new NoAgentAvailableException("Agent is Not Available");
				}
				else {
					sh.setDeliveryAgent(da);
					Shipment save=shipmentRepository.save(sh);
					res.setStatusCode(HttpStatus.OK.value());
					res.setMessage("Delivery Agent Assigned");
					res.setData(save);
				}
			}
			else
				throw new IdNotFoundException("Provide a Valid Id");
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Shipment>> assignWarehouse(Integer shipmentId,Integer warehouseId){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		Optional<Shipment> opts=shipmentRepository.findById(shipmentId);
		if(opts.isPresent()) {
			Shipment sh=opts.get();
			Optional<Warehouse> optw=warehouseRepository.findById(warehouseId);
			if(optw.isPresent()) {
				Warehouse wh=optw.get();
				sh.setWarehouse(wh);
				Shipment save=shipmentRepository.save(sh);
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Warehouse Assigned");
				res.setData(save);
			}
			else
				throw new IdNotFoundException("Provide a Valid Id");
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Shipment>> deleteShipment(Integer id){
		ResponseStructure<Shipment> res=new ResponseStructure<>();
		Optional<Shipment> opt=shipmentRepository.findById(id);
		if(opt.isPresent()) {
			shipmentRepository.delete(opt.get());
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Shipment Deleted");
			res.setData(null);
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByCustomer(@PathVariable Integer customerId){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findByCustomerId(customerId);
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Customer Details");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByWarehouse(Integer warehouseId){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findByWarehouseId(warehouseId);
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("warehouse Details");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByDeliveryAgent(Integer agentId){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findByDeliveryAgentId(agentId);
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>>
	getBySourceAndDestination(String source,String destination){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findBySourceAndDestination(source, destination);
		if(sh.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> getByDeliveryDate(LocalDate deliveryDate){
		ResponseStructure<List<Shipment>> res=new ResponseStructure<>();
		List<Shipment> sh=shipmentRepository.findByDeliveryDate(deliveryDate);
		if(sh.isEmpty())
			throw new NoRecordFoundException("No Record Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found");
			res.setData(sh);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Shipment>>>
	getByPaginationAndSorting(int pageNum,int pageSize,String fieldName){
		ResponseStructure<Page<Shipment>> res=new ResponseStructure<>();
		Page<Shipment> page=shipmentRepository.findAll(PageRequest.of(pageNum, pageSize,Sort.by(fieldName).ascending()));
		if(page.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Pagination and Sorting Done");
			res.setData(page);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}

	

}
