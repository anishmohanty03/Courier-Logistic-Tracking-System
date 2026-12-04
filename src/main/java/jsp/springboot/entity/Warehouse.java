package jsp.springboot.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Pattern;
@Entity
public class Warehouse {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String location;
	private Integer capacity;
	@Column(unique=true)
	@Pattern(regexp = "^[0-9]{10}$")
	private String contactNo;
	@JsonIgnore
	@OneToMany(mappedBy = "warehouse")
	private List<Shipment> shipment;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	public String getContactNo() {
		return contactNo;
	}
	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}
	public List<Shipment> getShipment() {
		return shipment;
	}
	public void setShipment(List<Shipment> shipment) {
		this.shipment = shipment;
	}
	@Override
	public String toString() {
		return "Warehouse [id=" + id + ", name=" + name + ", location=" + location + ", capacity=" + capacity
				+ ", contactNo=" + contactNo + ", shipment=" + shipment + "]";
	}
	


}
