package com.rating.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rating.exception.NotFoundException;
import com.rating.mode.Rating;
import com.rating.mode.RatingRequest;
import com.rating.repository.RatingRepository;

@Service
public class RatingService {
	
	@Autowired
	RatingRepository  Ratingrepository;
	
public Rating  UpdateAverage(String name , double star) {
		
		Rating rating = Ratingrepository.findByName(name);
		
		   if(rating == null) {
			  rating = new Rating();
			  
			  rating.setName(name);
			  rating.setAvgRating(star);
			  rating.setCount(1);
			  
		   }else { 
			   
			    int Count = rating.getCount();
			  double newAverage = (rating.getAvgRating()* Count + star) / (Count  + 1);
			    
			  rating.setAvgRating(newAverage);
			  rating.setCount(++ Count);
		   }
		  return  Ratingrepository.save(rating);
		 
		 
}
	
	
	public Rating fetchRating(String name) {
		
		Rating rating = Ratingrepository.findByName(name);
		
		if(rating == null) {
			throw new NotFoundException("Movie Not Found With Name : " + name);
		}
		return rating; 
	}
	
}
