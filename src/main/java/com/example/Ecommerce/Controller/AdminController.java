package com.example.Ecommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Ecommerce.Model.User;
import com.example.Ecommerce.Services.Userservice;
import com.example.Ecommerce.dto.Urequest;

@Controller
@RequestMapping("/Clix/Admin")
public class AdminController {

    @Autowired
    private Userservice usservice;


    @GetMapping("/Panel")
	public String adminDashboard() {
		return "adminpanel";
	}

    @GetMapping("/Allusers")
	public String Allstudents(Model model) {
		model.addAttribute("users", usservice.getallUsers());
		return "userlist";
	}

    @GetMapping("/update/{id}")
	public String updateform(@PathVariable Long id, Model model) {
		model.addAttribute("users",usservice.getStudentById(id));
		return "editform";
	}
    @PostMapping("/update")
	public String updatestudent(@ModelAttribute User request) {
		usservice.updateuser(request);
		return "redirect:/Clix/Admin/Allusers";
	}

    @GetMapping("/delete/{id}")
	public String deletestudent(@PathVariable Long id) {
		usservice.deleteuser(id);
		return "redirect:/Clix/Admin/Allusers";
	}
    
}
