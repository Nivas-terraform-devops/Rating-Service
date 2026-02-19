package com.rating.api;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rating.exception.NotFoundException;

import lombok.AllArgsConstructor;
import lombok.Getter;
@RestControllerAdvice
public class GlobalException {
	
	private static final Logger log = LoggerFactory.getLogger(GlobalException.class);
	
	@Getter
	@AllArgsConstructor
	  public static class  ErrorResponse {
		  
		  private String message;
		  public String getMessage() {
			return message;
		}

		  public void setMessage(String message) {
			  this.message = message;
		  }

		  public String getReson() {
			  return reson;
		  }

		  public void setReson(String reson) {
			  this.reson = reson;
		  }
            
		  
		  private String reson;
		  
		  ErrorResponse(String message, String reson){
			  
			  this.message = message;
			  this.reson = reson;
			  
		  }
	  }
	  
	 @ExceptionHandler(NotFoundException.class)
	 @ResponseBody
	 @ResponseStatus(HttpStatus.NOT_FOUND)
	 public ErrorResponse notfoundexception(NotFoundException ex) {
	 log.warn(ex.getMessage());
	    return new ErrorResponse (HttpStatus.NOT_FOUND.getReasonPhrase(), "Movie NotFound Bro Kindly check it once ");
	  
	    
	 }
}
