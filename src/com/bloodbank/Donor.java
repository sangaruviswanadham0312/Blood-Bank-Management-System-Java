package com.bloodbank;

public class Donor {
    private String donorId;
    private String name;
    private String bloodGroup;
    private String phone;
    private String city;
    public Donor(String donorId, String name, String bloodGroup, String phone, String city) {
        this.donorId = donorId;
        this.name = name;
        this.bloodGroup = bloodGroup.toUpperCase();
        this.phone = phone;
        this.city = city;
    }
    public String getDonorId() { return donorId; }
    public String getName() { return name; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    @Override
    public String toString() {
        return String.format("%-6s | %-18s | %-5s | %-12s | %s",
                donorId, name, bloodGroup, phone, city);
    }
}