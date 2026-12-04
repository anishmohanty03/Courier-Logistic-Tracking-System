package jsp.springboot.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Shipment;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment,Integer>{
	
	@Query("select s from Shipment s where s.trackingNo=:trackingNo")
	List<Shipment> getByTrackingNo(Integer trackingNo);
	
	List<Shipment> findByCustomerId(Integer customerId);
	
	List<Shipment> findByWarehouseId(Integer warehouseId);
	
	List<Shipment> findByDeliveryAgentId(Integer agentId);
	
	List<Shipment> findBySourceAndDestination(String source,String Destination);
	
	List<Shipment> findByDeliveryDate(LocalDate deliveryDate);

}
