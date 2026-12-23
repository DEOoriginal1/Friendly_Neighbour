package com.friendlyNeighbours.data.models;

import java.time.LocalDateTime;

public class Payment {
    private String contributionName;
    private double amount;
    private LocalDateTime paymentDate;

    public Payment(String contributionName, double amount) {
        this.contributionName = contributionName;
        this.amount = amount;
        this.paymentDate = LocalDateTime.now();

    }

    public double getAmount() {
        return amount;
    }

    public String getReceipt() {
        return "Contribution: " + contributionName
                + "\nAmount paid: ₦" + amount
                + "\nPayment date: " + paymentDate;
    }
}
