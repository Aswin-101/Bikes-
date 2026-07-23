package com.example.Ecommerce.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.Model.Product;
import com.example.Ecommerce.Repo.PRepo;
import com.example.Ecommerce.dto.Prequest;

@Service
public class Pservice {

    @Autowired
    private PRepo pdrepo;


	public List <Product> getAllProducts(){
		return pdrepo.findAll();	
	}
	
	public Product getproduct(Long id) {
		return pdrepo.findById(id).orElse(null);
	}
	
	public Product getcategory(String category) {
		return pdrepo.findByCategory(category);
	}
	
	public String createproduct(Prequest prequest) {
		Product prd = new Product();
		
		prd.setName(prequest.getName());
		prd.setDescription(prequest.getDescription());
		prd.setBrand(prequest.getBrand());
		prd.setPrice(prequest.getPrice());
		prd.setCategory(prequest.getCategory());
		prd.setImageurl(prequest.getImageurl());
		
		pdrepo.save(prd);
		
		return "Product Details Saved Successfully";
	}
	
	public void deleteproduct(Long id) {
		pdrepo.deleteById(id);
	}
    
}
