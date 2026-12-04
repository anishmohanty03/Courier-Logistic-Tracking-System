package jsp.springboot.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jsp.springboot.enums.ShipmentStatus;
@Entity
public class Shipment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	@Column(unique=true)
	private Integer trackingNo;
	private String source;
	private String destination;
	private Double weight;
	@CreationTimestamp
	private LocalDateTime shipmentDateTime;
	private LocalDate deliveryDate;
	@Enumerated(EnumType.STRING)
	private ShipmentStatus shipmentStatus;
//	@JsonIgnore
	@ManyToOne
	private Customer customer;
	@OneToOne(cascade=CascadeType.ALL,mappedBy = "shipment")
	private Payment payment;
	@ManyToOne
	private DeliveryAgent deliveryAgent;
	@OneToOne(cascade=CascadeType.ALL,mappedBy = "shipment")
	private PackageEntity packageEntity;
	@ManyToOne
	private Warehouse warehouse;
	@OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL)
	private List<TrackingHistory> trackingHistory;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getTrackingNo() {
		return trackingNo;
	}
	public void setTrackingNo(Integer trackingNo) {
		this.trackingNo = trackingNo;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
	}
	public LocalDateTime getShipmentDateTime() {
		return shipmentDateTime;
	}
	public void setShipmentDateTime(LocalDateTime shipmentDateTime) {
		this.shipmentDateTime = shipmentDateTime;
	}
	public LocalDate getDeliveryDate() {
		return deliveryDate;
	}
	public void setDeliveryDate(LocalDate deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	public ShipmentStatus getShipmentStatus() {
		return shipmentStatus;
	}
	public void setShipmentStatus(ShipmentStatus shipmentStatus) {
		this.shipmentStatus = shipmentStatus;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	public DeliveryAgent getDeliveryAgent() {
		return deliveryAgent;
	}
	public void setDeliveryAgent(DeliveryAgent deliveryAgent) {
		this.deliveryAgent = deliveryAgent;
	}
	public PackageEntity getPackageEntity() {
		return packageEntity;
	}
	public void setPackageEntity(PackageEntity packageEntity) {
		this.packageEntity = packageEntity;
	}
	public Warehouse getWarehouse() {
		return warehouse;
	}
	public void setWarehouse(Warehouse warehouse) {
		this.warehouse = warehouse;
	}
	public List<TrackingHistory> getTrackingHistory() {
		return trackingHistory;
	}
	public void setTrackingHistory(List<TrackingHistory> trackingHistory) {
		this.trackingHistory = trackingHistory;
	}
	@Override
	public String toString() {
		return "Shipment [id=" + id + ", trackingNo=" + trackingNo + ", source=" + source + ", destination="
				+ destination + ", weight=" + weight + ", shipmentDateTime=" + shipmentDateTime + ", deliveryDate="
				+ deliveryDate + ", shipmentStatus=" + shipmentStatus + ", customer=" + customer + ", payment="
				+ payment + ", deliveryAgent=" + deliveryAgent + ", packageEntity=" + packageEntity + ", warehouse="
				+ warehouse + ", trackingHistory=" + trackingHistory + "]";
	}
		

}
