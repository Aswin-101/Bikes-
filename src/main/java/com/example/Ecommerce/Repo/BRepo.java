package com.example.Ecommerce.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.Booking;
import com.example.Ecommerce.Model.User;

@Repository
public interface BRepo extends JpaRepository<Booking, Long> {

    List<Booking> findByUser(User user);

}