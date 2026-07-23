package com.example.Ecommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Ecommerce.Model.User;
import com.example.Ecommerce.Services.Logservice;
import com.example.Ecommerce.dto.Urequest;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/Clix")
public class LogController {

    @Autowired
    private Logservice logservice;

    @GetMapping("/signin")
    public String signin(Model model ) {
        model.addAttribute("request", new Urequest());
        return "Signin";
    }

    @PostMapping("/signin")
    public String signup(@Valid @ModelAttribute("request") Urequest urequest , BindingResult result , Model model) {

        if (result.hasErrors()) {
            return "signin";
        }
        String details = logservice.signup(urequest);
        model.addAttribute("details", details);
        return "redirect:/Clix/login";
             
    }

    @GetMapping("/login")
public String loginPage(Model model) {
    model.addAttribute("user", new User());
    return "login";
}

    @PostMapping("/login")
public String login(User user, HttpSession session) {

    User loggedUser = logservice.login(user.getEmail(), user.getPassword());

    if (loggedUser != null) {
        session.setAttribute("userId", loggedUser.getId());
        return "redirect:/Clix/Homepage";
    }

    return "login";
}
    
}
