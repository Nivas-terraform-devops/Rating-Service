package com.rating.mode;

import lombok.Data;

@Data
public class RatingRequest {
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getStar() {
		return star;
	}
	public void setStar(double star) {
		this.star = star;
	}
	private String name;
	private double star;
	
	
	}


