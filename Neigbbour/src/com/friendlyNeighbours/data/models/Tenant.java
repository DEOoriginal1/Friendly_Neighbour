package com.friendlyNeighbours.data.models;
import java.time.LocalDate;
import java.util.ArrayList;

public class Tenant extends User {
    private String roomNumber;
    private String contributionName;
    private double contributionAmount;
    private double amountPaid;
    private LocalDate paymentDeadline;
    private ArrayList<Payment> paymentHistory = new ArrayList<>();

    public Tenant(int userId, String fullName, String email, String password, String roomNumber) {
        super(userId, fullName, email, password);
        this.roomNumber = roomNumber;
    }

    public void setContribution(String name, double amount, LocalDate deadline) {
        contributionName = name;
        contributionAmount = amount;
        paymentDeadline = deadline;
        amountPaid = 0;
    }

    public String getContributionName() {
        return contributionName;
    }

    public LocalDate getPaymentDeadline() {
        return paymentDeadline;
    }

    public double getPaymentBalance() {
        return contributionAmount - amountPaid;
    }

    public double getTotalPaid() {
        double total = 0;

        for (Payment payment : paymentHistory) {
            total += payment.getAmount();
        }

        return total;
    }

    public boolean makePayment(double amount) {
        if (contributionName == null || amount <= 0 || amount > getPaymentBalance()) {
            return false;
        }

        Payment payment = new Payment(contributionName, amount);
        paymentHistory.add(payment);
        amountPaid += amount;
        return true;
    }

    public ArrayList<Payment> getPaymentHistory() {
        return new ArrayList<>(paymentHistory);
    }
}
