package com.example.Ecommerce.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.Model.User;
import com.example.Ecommerce.Repo.URepo;
import com.example.Ecommerce.dto.Urequest;

@Service
public class Userservice {

    @Autowired
    private URepo urepo;

    public List<User> getallUsers(){
       return urepo.findAll();
    }

    public User getStudentById(Long id){
        return urepo.findById(id).orElse(null);
    }

    public User getStudentByemail(String email){
        return urepo.findByEmail(email);
    }

    public String updateuser(User urequest){
        User existinUser = urepo.findById(urequest.getId()).orElse(null);
        if (existinUser == null) {
            return "User does not exist";        
        }

        existinUser.setName(urequest.getName());
        existinUser.setAge(urequest.getAge());
        existinUser.setEmail(urequest.getEmail());
        existinUser.setNumber(urequest.getNumber());
        existinUser.setAddress(urequest.getAddress());

        urepo.save(urequest);
        return "User details updated successfully";
     
    }

    public void deleteuser(Long id){
        urepo.deleteById(id);
    }

    
}
