package com.rating;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import com.rating.mode.Rating;
import com.rating.mode.RatingRequest;
import com.rating.repository.RatingRepository;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class RatingApplicationTests {
	
	@Autowired
	MockMvc mvc;
	
	@Autowired
	RatingRepository Ratingrepository;
	
	
	@Autowired
	ObjectMapper objectMapper;
	
	
	@Test
	void giveRating_whenisSaved_Returnrating()throws Exception {
		    RatingRequest request = new RatingRequest();
		    
		      request.setName("RRR");
		      request.setStar(4.2);
		      
		      mvc.perform(post("/ratings")
		                .contentType(MediaType.APPLICATION_JSON)
		                .content(objectMapper.writeValueAsString(request)))
		                .andDo(print())
		                .andExpect(status().isOk())
		                .andExpect(jsonPath("$.name").value("RRR"))
		                .andExpect(jsonPath("$.avgRating").value(4.2))
		                .andExpect(jsonPath("$.count").value(1));
		                
		    }
	@Test
	void giveRating_whenUpdateRating_ReturnUpdateRating()throws Exception {
		
		    RatingRequest request = new RatingRequest();
		       request.setName("RRR");
		       request.setStar(4.2);
		       
		         
		       
		    mvc.perform(put("/ratings/RRR"))
		    .andDo(print())
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.name").value("RRR"))
	        .andExpect(jsonPath("$.avgRating").value(4.5))
	        .andExpect(jsonPath("$.Count").value(2));
		
	}
	
	
	@Test
	void giveRating_whenRatingGet_ReturnGetRating() throws Exception{
		
		  Rating rating = new Rating();
		    rating.setName("RRR");
		    rating.setAvgRating(4.2);
		    rating.setCount(1);
		    
		    Ratingrepository.save(rating);
		    rating.setAvgRating(5);
		    rating.setCount(2);
	      mvc.perform(get("/ratings/RRR"))
	         .andDo(print())
	        .andExpect(status().isOk())
	        
	        .andExpect(jsonPath("$.name").value("RRR"))
          .andExpect(jsonPath("$.avgRating").value(4.2))
          .andExpect(jsonPath("$.count").value(1));
	      
	}

		
	}
	
	

