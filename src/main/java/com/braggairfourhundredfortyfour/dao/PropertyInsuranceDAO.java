package com.braggairfourhundredfortyfour.dao;

import java.util.List;
import java.util.Date;

import com.braggairfourhundredfortyfour.dao.GenericDAO;
import com.braggairfourhundredfortyfour.domain.PropertyInsurance;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface PropertyInsuranceDAO extends GenericDAO<PropertyInsurance, Integer> {
  
	List<PropertyInsurance> findAll();
	


}

