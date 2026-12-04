package jsp.springboot.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jsp.springboot.enums.TrackingHistoryStatus;

@Entity
public class TrackingHistory {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String location;
	private String remarks;
	@Enumerated(EnumType.STRING)
	private TrackingHistoryStatus trackingHistoryStatus;
	@ManyToOne
	@JoinColumn(name="shipment_id")
	@JsonIgnore
	private Shipment shipment;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public TrackingHistoryStatus getTrackingHistoryStatus() {
		return trackingHistoryStatus;
	}
	public void setTrackingHistoryStatus(TrackingHistoryStatus trackingHistoryStatus) {
		this.trackingHistoryStatus = trackingHistoryStatus;
	}
	public Shipment getShipment() {
		return shipment;
	}
	public void setShipment(Shipment shipment) {
		this.shipment = shipment;
	}
	@Override
	public String toString() {
		return "TrackingHistory [id=" + id + ", location=" + location + ", remarks=" + remarks
				+ ", trackingHistoryStatus=" + trackingHistoryStatus + ", shipment=" + shipment + "]";
	}
	

}
