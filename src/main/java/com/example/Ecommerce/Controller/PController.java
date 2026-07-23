package com.example.Ecommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Ecommerce.Services.Pservice;
import com.example.Ecommerce.dto.Prequest;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/Clix")
public class PController {

    @Autowired
    private Pservice prdservice;

    @GetMapping("/Admin/allproducts")
	public String Allproducts(Model model) {
		model.addAttribute("products", prdservice.getAllProducts());
		return "productlist";
	}
	
	@GetMapping("/newproduct")
	public String newproduct(Model model) {
		model.addAttribute("prequest", new Prequest());
		return "productregister";
	}
	
	@PostMapping("/newproduct")
	public String registerproduct(@Valid @ModelAttribute("prequest") Prequest prequest ,BindingResult error ,Model model  ) {
		
		if(error.hasErrors()) {
			return "productregister";
		}
		
		String Prmessage = prdservice.createproduct(prequest);
		model.addAttribute("message" , Prmessage);
		return "redirect:/Clix/newproduct";
		
	}
	
	@GetMapping("/deleteproduct/{id}")
	public String dltproduct(@PathVariable Long id) {
		prdservice.deleteproduct(id);
		return "redirect:/Clix/Admin/allproducts";
	}

    
}
