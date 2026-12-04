package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.TrackingHistory;
import jsp.springboot.enums.TrackingHistoryStatus;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.TrackingHistoryRepository;

@Service
public class TrackingHistoryService {
	
	@Autowired
	private TrackingHistoryRepository trackingHistoryRepository;
	
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getAllTrackingHistory(){
		ResponseStructure<List<TrackingHistory>> res=new ResponseStructure<>();
		List<TrackingHistory> th=trackingHistoryRepository.findAll();
		if(th.isEmpty())
			throw new NoRecordFoundException("No Record Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Record Found");
			res.setData(th);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<TrackingHistory>> getById(Integer id){
		ResponseStructure<TrackingHistory> res=new ResponseStructure<>();
		Optional<TrackingHistory> opt=trackingHistoryRepository.findById(id);
		if(opt.isPresent()){
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Tracking History Information Based on Id");
			res.setData(opt.get());
		}
		else
			throw new IdNotFoundException("Provide a Valid Id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getByTrackingNo(@PathVariable Integer trackingNo){
		ResponseStructure<List<TrackingHistory>> res=new ResponseStructure<>();
		List<TrackingHistory> th=trackingHistoryRepository.findByShipmentTrackingNo(trackingNo);
		if(th.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Records Based on TrackingNo");
			res.setData(th);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
	getByTrackingHistoryStatus(TrackingHistoryStatus trackingHistoryStatus){
		ResponseStructure<List<TrackingHistory>> res=new ResponseStructure<>();
		List<TrackingHistory> th=trackingHistoryRepository.findByTrackingHistoryStatus(trackingHistoryStatus);
		if(th.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Tracking History Records Based on Status");
			res.setData(th);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
}
