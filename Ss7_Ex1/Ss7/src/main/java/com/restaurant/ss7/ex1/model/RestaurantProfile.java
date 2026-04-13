package com.restaurant.ss7.ex1.model;

public class RestaurantProfile {
    private String name;
    private String phone;
    private boolean active;

    public RestaurantProfile(String name, String phone, boolean active) {
        this.name = name;
        this.phone = phone;
        this.active = active;
    }
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setName(String name) {
        this.name = name;
    }

}
