package com.charity;

import java.util.ArrayList;
import java.util.List;

public class Donor extends BaseEntity {
    private String name;
    private String email;
    private final List<Donation> donations = new ArrayList<>();

    public Donor(int id, String name, String email) {
        super(id);
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    public void addDonation(Donation donation) {
        if (donation != null && !donations.contains(donation)) donations.add(donation);
    }

    public List<Donation> getDonations() { return new ArrayList<>(donations); }

    public double getTotalDonated() {
        double total = 0;
        for (Donation donation : donations) total += donation.getAmount();
        return total;
    }

    @Override
    public String toString() {
        return "Donor{id=" + getId() + ", name='" + name + "', email='" + email
                + "', totalDonated=" + getTotalDonated() + " KZT}";
    }
}
