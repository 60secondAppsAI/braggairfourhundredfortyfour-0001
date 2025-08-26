package com.braggairfourhundredfortyfour.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="rooms")
@Getter @Setter @NoArgsConstructor
public class Room {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="room_id")
	private Integer roomId;
    
  	@Column(name="property_id")
	private Integer propertyId;
    
  	@Column(name="room_type")
	private String roomType;
    
  	@Column(name="price_per_night")
	private double pricePerNight;
    
  	@Column(name="availability_status")
	private String availabilityStatus;
    

}
