package com.re.session07.bai1.controller;

import com.re.session07.bai1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/merchant")
public class RestaurantController {

    @GetMapping("/profile")
    public String showForm(Model model) {
        model.addAttribute("restaurantProfile", new RestaurantProfile());
        return "profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute RestaurantProfile restaurantProfile) {
        System.out.println("Tên quán: " + restaurantProfile.getName());
        System.out.println("Phone: " + restaurantProfile.getPhone());
        System.out.println("Active: " + restaurantProfile.isActive());
        return "success";
    }
}