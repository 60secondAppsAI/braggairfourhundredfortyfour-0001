package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.Review;
import com.braggairfourhundredfortyfour.dto.ReviewDTO;
import com.braggairfourhundredfortyfour.dto.ReviewSearchDTO;
import com.braggairfourhundredfortyfour.dto.ReviewPageDTO;
import com.braggairfourhundredfortyfour.dto.ReviewConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReviewService extends GenericService<Review, Integer> {

	List<Review> findAll();

	ResultDTO addReview(ReviewDTO reviewDTO, RequestDTO requestDTO);

	ResultDTO updateReview(ReviewDTO reviewDTO, RequestDTO requestDTO);

    Page<Review> getAllReviews(Pageable pageable);

    Page<Review> getAllReviews(Specification<Review> spec, Pageable pageable);

	ResponseEntity<ReviewPageDTO> getReviews(ReviewSearchDTO reviewSearchDTO);
	
	List<ReviewDTO> convertReviewsToReviewDTOs(List<Review> reviews, ReviewConvertCriteriaDTO convertCriteria);

	ReviewDTO getReviewDTOById(Integer reviewId);



	
}
