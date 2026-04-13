package com.restaurant.ss7.ex1.controller;

import com.restaurant.ss7.ex1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RestaurantController {

    @PostMapping("/merchant/update-profile")
    public String updateProfile(RestaurantProfile profile) {
        System.out.println("Tên quán: " + profile.getName());
        System.out.println("Số điện thoại: " + profile.getPhone());
        System.out.println("Đang mở cửa: " + profile.isActive());
        // Gọi Service lưu DB...
        return "success";
    }
}
