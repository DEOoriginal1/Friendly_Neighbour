package com.friendlyNeighbours.data.models;
import java.time.LocalDate;
import java.util.ArrayList;

public class Landlord extends User {
    private ArrayList<Tenant> tenants = new ArrayList<>();
    private String contributionName;
    private double contributionAmount;
    private LocalDate paymentDeadline;

    public Landlord(int userId, String fullName, String email, String password) {
        super(userId, fullName, email, password);
    }

    public void addTenant(Tenant tenant) {
        if (!tenants.contains(tenant)) {
            tenants.add(tenant);

            if (contributionName != null) {
                tenant.setContribution(contributionName, contributionAmount, paymentDeadline);
            }
        }
    }

    public void removeTenant(Tenant tenant) {
        tenants.remove(tenant);
    }

    public int getNumberOfTenants() {
        return tenants.size();
    }

    public void createContribution(String name, double amount, LocalDate deadline) {
        if (amount <= 0) {
            return;
        }

        contributionName = name;
        contributionAmount = amount;
        paymentDeadline = deadline;

        for (Tenant tenant : tenants) {
            tenant.setContribution(name, amount, deadline);
        }
    }

    public double getTotalPayments() {
        double total = 0;

        for (Tenant tenant : tenants) {
            total += tenant.getTotalPaid();
        }

        return total;
    }
}
