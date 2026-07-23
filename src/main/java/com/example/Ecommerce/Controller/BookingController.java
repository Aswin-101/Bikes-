package com.example.Ecommerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Ecommerce.Model.BookingStatus;
import com.example.Ecommerce.Model.Product;
import com.example.Ecommerce.Services.Bservice;
import com.example.Ecommerce.Services.Pservice;
import com.example.Ecommerce.dto.Brequest;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/Clix")
public class BookingController {

    @Autowired
    private Bservice bservice;

    @Autowired
    private Pservice pservice;



    @GetMapping("/allbookings")
    public String allBookings(Model model) {
        model.addAttribute("bookings", bservice.getAllBookings());
        model.addAttribute("statuses", BookingStatus.values());
        return "bookinglist";
    }

     @GetMapping("/Order/{productId}")
    public String bookingForm(@PathVariable Long productId, Model model) {
        Product product = pservice.getproduct(productId);

        Brequest request = new Brequest();
        request.setProductId(productId);
        model.addAttribute("booking", request);
        model.addAttribute("product", product);
        return "bookingform";
    }

    @PostMapping("/Order/save")
    public String saveBooking(@ModelAttribute Brequest request, HttpSession session) {

    Long userId = (Long) session.getAttribute("userId");
    request.setUserId(userId);

    bservice.createbooking(request);
    return "redirect:/Clix/success";
}

    @GetMapping("/success")
    public String success() {
        return "bookingsuccess";
    }


    @PostMapping("/updateStatus")
    public String updateStatus(Long bookingId, BookingStatus status) {
    bservice.updateStatus(bookingId, status);

    return "redirect:/Clix/allbookings";
}


    
}
