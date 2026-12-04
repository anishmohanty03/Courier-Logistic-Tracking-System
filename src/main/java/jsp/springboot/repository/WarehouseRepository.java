package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse,Integer>{
	
	@Query("select w from Warehouse w where w.location=:location")
	List<Warehouse> getByLocation(String location);
	
	@Query("select w from Warehouse w where w.capacity>:capacity")
	List<Warehouse> getByCapacityGreaterThan(Integer capacity);

}
