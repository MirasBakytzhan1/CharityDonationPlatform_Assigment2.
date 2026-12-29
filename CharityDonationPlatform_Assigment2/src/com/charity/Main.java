package com.charity;

public class Main {
    public static void main(String[] args) {
        Donor donor1 = new Donor(1, "Alex Morgan", "alex@example.com");
        Donor donor2 = new Donor(2, "Daniel Lee", "daniel@example.com");
        Charity charity = new Charity(1, "Hope Foundation",
                "Supporting education and healthcare.");
        DonationManager manager = new DonationManager();

        manager.addDonation(new Donation(101, 5000, "19.12.2026",
                "Education support", donor1, charity));
        manager.addDonation(new Donation(102, 10000, "20.12.2026",
                "Healthcare support", donor2, charity));
        manager.addDonation(new Donation(103, 2500, "21.12.2026",
                "School supplies", donor1, charity));
        manager.addDonation(new Donation(104, 7500, "22.12.2026",
                "Education program", donor2, charity));

        // Polymorphism: one parent type refers to different child objects.
        BaseEntity[] entities = { donor1, donor2, charity };
        System.out.println("=== POLYMORPHISM ===");
        for (BaseEntity entity : entities) System.out.println(entity);

        System.out.println("\n=== ALL DONATIONS ===");
        manager.printDonations(manager.getAllDonations());

        System.out.println("\n=== SEARCH: ID 102 ===");
        System.out.println(manager.findById(102));

        System.out.println("\n=== FILTER: AMOUNT >= 5000 KZT ===");
        manager.printDonations(manager.filterByMinimumAmount(5000));

        System.out.println("\n=== FILTER: PURPOSE CONTAINS 'education' ===");
        manager.printDonations(manager.filterByPurpose("education"));

        System.out.println("\n=== SORT: ASCENDING ===");
        manager.printDonations(manager.sortByAmountAscending());

        System.out.println("\n=== SORT: DESCENDING ===");
        manager.printDonations(manager.sortByAmountDescending());

        System.out.println("\n=== TOTALS ===");
        System.out.println(donor1.getName() + ": " + donor1.getTotalDonated() + " KZT");
        System.out.println(donor2.getName() + ": " + donor2.getTotalDonated() + " KZT");
        System.out.println(charity.getName() + ": " + charity.getTotalDonations() + " KZT");

        System.out.println("\n=== equals() AND hashCode() ===");
        Donor sameIdDonor = new Donor(1, "Different Name", "different@example.com");
        System.out.println("donor1 equals sameIdDonor: " + donor1.equals(sameIdDonor));
        System.out.println("donor1 hashCode: " + donor1.hashCode());
        System.out.println("sameIdDonor hashCode: " + sameIdDonor.hashCode());
    }
}
