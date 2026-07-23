package com.example.Ecommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Ecommerce.Services.Pservice;


@Controller
@RequestMapping("/Clix")
public class Homecontroller {

    @Autowired
    private Pservice prdservice;

    @GetMapping("/Homepage")
    public String homepage(Model model) {
        model.addAttribute("products", prdservice.getAllProducts());
        return "Homepage";
    }

    

    
    
}
