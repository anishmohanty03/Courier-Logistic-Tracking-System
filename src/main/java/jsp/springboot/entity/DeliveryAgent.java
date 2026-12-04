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
public class DeliveryAgent {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@Column(unique=true)
	@Pattern(regexp = "^[0-9]{10}$")
	private String phone;
	@Column(unique=true)
	private Integer vehicleNo;
	private Boolean availabilityStatus;
	private Integer rating;
	@JsonIgnore
	@OneToMany(mappedBy = "deliveryAgent")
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
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public Integer getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(Integer vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	public Boolean getAvailabilityStatus() {
		return availabilityStatus;
	}
	public void setAvailabilityStatus(Boolean availabilityStatus) {
		this.availabilityStatus = availabilityStatus;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public List<Shipment> getShipment() {
		return shipment;
	}
	public void setShipment(List<Shipment> shipment) {
		this.shipment = shipment;
	}
	@Override
	public String toString() {
		return "DeliveryAgent [id=" + id + ", name=" + name + ", phone=" + phone + ", vehicleNo=" + vehicleNo
				+ ", availabilityStatus=" + availabilityStatus + ", rating=" + rating + ", shipment=" + shipment + "]";
	}
			

}
