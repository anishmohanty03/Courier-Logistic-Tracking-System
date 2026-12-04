package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.DeliveryAgent;

@Repository
public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent,Integer>{
	
	@Query("select d from DeliveryAgent d where d.vehicleNo=:vehicleNo")
	List<DeliveryAgent> getByVehicleNo(Integer vehicleNo);
	
	@Query("select d from DeliveryAgent d where d.phone=:phone")
	List<DeliveryAgent> getByContact(String phone);
	
	@Query("select d from DeliveryAgent d where d.rating>:rating")
	List<DeliveryAgent> getByRatingGreaterThan(Integer rating);

}
