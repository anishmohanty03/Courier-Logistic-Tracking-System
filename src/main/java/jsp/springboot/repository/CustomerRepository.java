package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer>{
	
	@Query("select c from Customer c where c.email=:email")
	List<Customer> getByEmail(String email);
	
	@Query("select c from Customer c where c.phone=:phone")
	List<Customer> getByContact(String phone);

}
