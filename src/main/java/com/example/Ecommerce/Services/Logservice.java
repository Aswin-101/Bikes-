package com.example.Ecommerce.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.Model.User;
import com.example.Ecommerce.Repo.URepo;
import com.example.Ecommerce.dto.Urequest;

@Service
public class Logservice {

    @Autowired
    private URepo urepo;

    public String signup(Urequest urequest){
        if (urepo.findByEmail(urequest.getEmail()) != null) {
            return "Email already exists";
        }
        User user = new User();

        user.setName(urequest.getName());
        user.setAge(urequest.getAge());
        user.setEmail(urequest.getEmail());
        user.setNumber(urequest.getNumber());
        user.setPassword(urequest.getPassword());
        user.setAddress(urequest.getAddress());
        
        urepo.save(user);

        return "User Registered Successfully";
    }

   public User login(String email, String password) {
    User user = urepo.findByEmail(email);

    if (user != null && user.getPassword().equals(password)) {
        return user;
    }

    return null;
}
}
