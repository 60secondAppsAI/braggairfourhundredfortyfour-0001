package com.braggairfourhundredfortyfour.dao;

import java.util.List;
import java.util.Date;

import com.braggairfourhundredfortyfour.dao.GenericDAO;
import com.braggairfourhundredfortyfour.domain.PropertyRule;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface PropertyRuleDAO extends GenericDAO<PropertyRule, Integer> {
  
	List<PropertyRule> findAll();
	


}

