package com.charity;

public class Donation extends BaseEntity {
    private double amount;
    private String date;
    private String purpose;
    private Donor donor;
    private Charity charity;

    public Donation(int id, double amount, String date, String purpose,
                    Donor donor, Charity charity) {
        super(id);
        setAmount(amount);
        this.date = date;
        this.purpose = purpose;
        this.donor = donor;
        this.charity = charity;
    }

    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getPurpose() { return purpose; }
    public Donor getDonor() { return donor; }
    public Charity getCharity() { return charity; }

    public void setAmount(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        this.amount = amount;
    }
    public void setDate(String date) { this.date = date; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public void setDonor(Donor donor) { this.donor = donor; }
    public void setCharity(Charity charity) { this.charity = charity; }

    @Override
    public String toString() {
        return "Donation{id=" + getId() + ", amount=" + amount + " KZT, date='" + date
                + "', purpose='" + purpose + "', donor='" + donor.getName()
                + "', charity='" + charity.getName() + "'}";
    }
}
