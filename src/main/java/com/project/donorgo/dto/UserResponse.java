package com.project.donorgo.dto;

public class UserResponse {

    private String name;
    private String email;
    private String phone;
    private String address;

    private boolean isDonor;
    private String bloodGroup;


    // Constructor
    public UserResponse(String name, String email, String phone, String address,
                        boolean isDonor, String bloodGroup) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.isDonor = isDonor;
        this.bloodGroup = bloodGroup;

    }

    // Getters & Setters


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean getIsDonor() { return isDonor; }
    public void setIsDonor(boolean isDonor) { this.isDonor = isDonor; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }



}
