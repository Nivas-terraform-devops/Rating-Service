package com.rating.api;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rating.mode.Rating;
import com.rating.mode.RatingRequest;
import com.rating.service.RatingService;

@RestController
@RequestMapping("/ratings")
public class Controller {

	  private static final Logger log = LoggerFactory.getLogger(Controller.class);
    @Autowired
    RatingService ratingService;

    @GetMapping("/{name}")
    public ResponseEntity<Rating> getRating(@PathVariable String name) {
        Rating rating = ratingService.fetchRating(name);
        return ResponseEntity.ok(rating);
    }

    @PostMapping
    public ResponseEntity<Rating>updateAvgRating(@RequestBody RatingRequest request) {

        Rating rating = ratingService.UpdateAverage(
                request.getName(),
                request.getStar()   // ✅ correct method name
        );
        
          log.info("returning new avg move:{}" , request.getName());

        return ResponseEntity.ok(rating); // ✅ must return something
    }
}
