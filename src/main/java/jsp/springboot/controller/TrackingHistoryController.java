package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.TrackingHistory;
import jsp.springboot.enums.TrackingHistoryStatus;
import jsp.springboot.service.TrackingHistoryService;

@RequestMapping("/trackingHistory")
@RestController
public class TrackingHistoryController {
	
	@Autowired
	private TrackingHistoryService trackingHistoryService;
	
	@GetMapping("/allTrackingHistory")
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getAllTrackingHistory(){
		return trackingHistoryService.getAllTrackingHistory();
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseStructure<TrackingHistory>> getById(@PathVariable Integer id){
		return trackingHistoryService.getById(id);			
	}
	
	@GetMapping("/trackingNo/{trackingNo}")
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>> getByTrackingNo(@PathVariable Integer trackingNo){
		return trackingHistoryService.getByTrackingNo(trackingNo);
	}

	@GetMapping("/status/{trackingHistoryStatus}")
	public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
	getByTrackingHistoryStatus(@PathVariable TrackingHistoryStatus trackingHistoryStatus){
		return trackingHistoryService.getByTrackingHistoryStatus(trackingHistoryStatus);
	}

}
