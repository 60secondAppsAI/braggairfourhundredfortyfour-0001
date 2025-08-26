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
@Table(name="property_insurances")
@Getter @Setter @NoArgsConstructor
public class PropertyInsurance {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="property_insurance_id")
	private Integer propertyInsuranceId;
    
  	@Column(name="property_id")
	private Integer propertyId;
    
  	@Column(name="insurance_provider")
	private String insuranceProvider;
    
  	@Column(name="policy_number")
	private String policyNumber;
    
  	@Column(name="coverage_amount")
	private double coverageAmount;
    

}
