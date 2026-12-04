package jsp.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Integer>{

}
