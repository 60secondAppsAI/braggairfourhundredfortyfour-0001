package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.PropertyRule;
import com.braggairfourhundredfortyfour.dto.PropertyRuleDTO;
import com.braggairfourhundredfortyfour.dto.PropertyRuleSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyRulePageDTO;
import com.braggairfourhundredfortyfour.dto.PropertyRuleConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyRuleService extends GenericService<PropertyRule, Integer> {

	List<PropertyRule> findAll();

	ResultDTO addPropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

    Page<PropertyRule> getAllPropertyRules(Pageable pageable);

    Page<PropertyRule> getAllPropertyRules(Specification<PropertyRule> spec, Pageable pageable);

	ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO);
	
	List<PropertyRuleDTO> convertPropertyRulesToPropertyRuleDTOs(List<PropertyRule> propertyRules, PropertyRuleConvertCriteriaDTO convertCriteria);

	PropertyRuleDTO getPropertyRuleDTOById(Integer propertyRuleId);



	
}
