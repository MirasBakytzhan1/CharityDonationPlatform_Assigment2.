package com.charity;

import java.util.ArrayList;
import java.util.List;

public class Charity extends BaseEntity {
    private String name;
    private String description;
    private final List<Donation> donations = new ArrayList<>();

    public Charity(int id, String name, String description) {
        super(id);
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    public void receiveDonation(Donation donation) {
        if (donation != null && !donations.contains(donation)) donations.add(donation);
    }

    public List<Donation> getDonations() { return new ArrayList<>(donations); }

    public double getTotalDonations() {
        double total = 0;
        for (Donation donation : donations) total += donation.getAmount();
        return total;
    }

    @Override
    public String toString() {
        return "Charity{id=" + getId() + ", name='" + name + "', description='"
                + description + "', totalDonations=" + getTotalDonations() + " KZT}";
    }
}
