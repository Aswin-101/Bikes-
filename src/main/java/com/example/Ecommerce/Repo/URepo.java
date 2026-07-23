package com.example.Ecommerce.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.User;
import java.util.Optional;


@Repository

public interface URepo extends JpaRepository<User, Long>{

    Optional<User>findById(Long id);

    User findByEmail(String email);

    User findByNumber(String number);

} 
