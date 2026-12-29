package com.charity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DonationManager {
    private final List<Donation> donations = new ArrayList<>();

    public void addDonation(Donation donation) {
        if (donation != null && !donations.contains(donation)) {
            donations.add(donation);
            donation.getDonor().addDonation(donation);
            donation.getCharity().receiveDonation(donation);
        }
    }

    public List<Donation> getAllDonations() { return new ArrayList<>(donations); }

    public Donation findById(int id) {
        for (Donation donation : donations) {
            if (donation.getId() == id) return donation;
        }
        return null;
    }

    public List<Donation> filterByMinimumAmount(double minimumAmount) {
        return donations.stream()
                .filter(d -> d.getAmount() >= minimumAmount)
                .collect(Collectors.toList());
    }

    public List<Donation> filterByPurpose(String keyword) {
        String search = keyword.toLowerCase();
        return donations.stream()
                .filter(d -> d.getPurpose().toLowerCase().contains(search))
                .collect(Collectors.toList());
    }

    public List<Donation> sortByAmountAscending() {
        return donations.stream()
                .sorted(Comparator.comparingDouble(Donation::getAmount))
                .collect(Collectors.toList());
    }

    public List<Donation> sortByAmountDescending() {
        return donations.stream()
                .sorted(Comparator.comparingDouble(Donation::getAmount).reversed())
                .collect(Collectors.toList());
    }

    public void printDonations(List<Donation> list) {
        if (list.isEmpty()) {
            System.out.println("No donations found.");
            return;
        }
        for (Donation donation : list) System.out.println(donation);
    }
}
