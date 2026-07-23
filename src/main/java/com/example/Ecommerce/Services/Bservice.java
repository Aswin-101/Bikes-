package com.example.Ecommerce.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.Model.Booking;
import com.example.Ecommerce.Model.BookingStatus;
import com.example.Ecommerce.Model.Product;
import com.example.Ecommerce.Model.User;
import com.example.Ecommerce.Repo.BRepo;
import com.example.Ecommerce.Repo.PRepo;
import com.example.Ecommerce.Repo.URepo;
import com.example.Ecommerce.dto.Brequest;

@Service
public class Bservice {

    @Autowired
    private BRepo brepo;

    @Autowired
    private PRepo prepo;

    @Autowired
    private URepo urepo;


    public List<Booking> getAllBookings(){
       return brepo.findAll();
    }

    public Booking getBookingById(Long id) {
        return brepo.findById(id).orElse(null);
    }

    public void deleteBooking(Long id) {
        brepo.deleteById(id);
    }

    public Booking createbooking(Brequest brequest){
        System.out.println("Product ID: " + brequest.getProductId());
        Product prd = prepo.findById(brequest.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
        System.out.println("User ID: " + brequest.getUserId());
        User user = urepo.findById(brequest.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));


        Booking book = new Booking();

        book.setProduct(prd);
        book.setUser(user);
        book.setBookingDate(LocalDate.now());
        book.setStatus(BookingStatus.PENDING);

        return brepo.save(book);
    }

    public void updateStatus(Long bookingId, BookingStatus status) {

    Booking booking = brepo.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
    booking.setStatus(status);

    brepo.save(booking);
}






 }

