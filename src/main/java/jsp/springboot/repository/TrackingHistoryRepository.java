package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.TrackingHistory;
import jsp.springboot.enums.TrackingHistoryStatus;

@Repository
public interface TrackingHistoryRepository extends JpaRepository<TrackingHistory,Integer>{
	
	List<TrackingHistory> findByTrackingHistoryStatus(TrackingHistoryStatus trackingHistoryStatus);
	
	List<TrackingHistory> findByShipmentTrackingNo(Integer trackingNo);

}
