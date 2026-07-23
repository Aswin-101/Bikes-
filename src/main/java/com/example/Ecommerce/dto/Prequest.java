package com.example.Ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prequest {
    public String name;
	public String description;
	public String brand;
	public Long price;
	public String category;
	public String imageurl;
}
