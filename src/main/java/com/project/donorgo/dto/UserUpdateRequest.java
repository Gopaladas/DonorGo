package com.project.donorgo.dto;

public class UserUpdateRequest {
    private String name;
    private String phone;
    private String address;
    private String bloodGroup;
    private Boolean isDonor;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public Boolean getIsDonor() {
        return isDonor;
    }

    public void setIsDonor(Boolean isDonor) {
        this.isDonor = isDonor;
    }
}
