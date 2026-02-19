package com.rating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rating.mode.Rating;


@Repository
public interface RatingRepository extends JpaRepository<Rating , Long> {
	
	 Rating  findByName(String name);
	 
	public List<Rating> findByAvgRatingBetween(double min, double max);
	
	

}
