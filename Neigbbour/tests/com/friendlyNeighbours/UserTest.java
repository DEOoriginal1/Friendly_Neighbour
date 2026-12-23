package com.friendlyNeighbours;

import com.friendlyNeighbours.data.models.Landlord;
import com.friendlyNeighbours.data.models.Tenant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    private Landlord landlord;
    private Tenant tenant;

    @BeforeEach
    public void setUp() {
        landlord = new Landlord(1, "DEO", "DEO@gmail.com", "1234");
        tenant = new Tenant(2, "Jasmine", "Jasmine@gmail.com", "5678", "Room 1");
    }

    @Test
    public void testThatUserCanLoginWithCorrectDetails() {
        assertTrue(tenant.login("Jasmine@gmail.com", "5678"));
    }

    @Test
    public void testThatUserCannotLoginWithIncorrectDetails() {
        assertFalse(tenant.login("Jasmine@gmail.com", "5565"));
    }

    @Test
    public void testThatUserCanGetUserIdWithCorrectDetails() {
        assertEquals(2, tenant.getUserId("Jasmine@gmail.com", "5678"));
    }

    @Test
    public void testThatUserCannotGetUserIdWithIncorrectDetails() {
        assertThrows(IllegalArgumentException.class, () -> tenant.getUserId("Jasmine@gmail.com", "5565"));
    }

    @Test
    public void testThatLandlordCanAddTenant() {
        landlord.addTenant(tenant);
        assertEquals(1, landlord.getNumberOfTenants());
    }

    @Test
    public void testThatLandlordCannotAddSameTenantTwice() {
        landlord.addTenant(tenant);
        landlord.addTenant(tenant);
        assertEquals(1, landlord.getNumberOfTenants());
    }

    @Test
    public void testThatLandlordCanRemoveTenant() {
        landlord.addTenant(tenant);
        landlord.removeTenant(tenant);
        assertEquals(0, landlord.getNumberOfTenants());
    }

    @Test
    public void testThatLandlordCanCreateContribution() {
        landlord.addTenant(tenant);
        LocalDate deadline = LocalDate.now().plusDays(7);

        landlord.createContribution("NEPA Bill", 5000, deadline);

        assertEquals("NEPA Bill", tenant.getContributionName());
        assertEquals(5000.0, tenant.getPaymentBalance());
        assertEquals(deadline, tenant.getPaymentDeadline());
    }

    @Test
    public void testThatTenantCanMakePayment() {
        landlord.addTenant(tenant);
        landlord.createContribution("NEPA Bill", 5000, LocalDate.now());

        assertTrue(tenant.makePayment(5000));
        assertEquals(0.0, tenant.getPaymentBalance());
    }

    @Test
    public void testThatPartialPaymentReducesBalance() {
        landlord.addTenant(tenant);
        landlord.createContribution("NEPA Bill", 5000, LocalDate.now());

        assertTrue(tenant.makePayment(2000));
        assertEquals(3000.0, tenant.getPaymentBalance());
    }

    @Test
    public void testThatInvalidPaymentIsRejected() {
        landlord.addTenant(tenant);
        landlord.createContribution("NEPA Bill", 5000, LocalDate.now());

        assertFalse(tenant.makePayment(0));
        assertFalse(tenant.makePayment(-100));
        assertFalse(tenant.makePayment(6000));
        assertEquals(5000.0, tenant.getPaymentBalance());
    }

    @Test
    public void testThatTenantCannotPayWithoutContribution() {
        assertFalse(tenant.makePayment(5000));
    }

    @Test
    public void testThatPaymentIsRecordedInHistory() {
        landlord.addTenant(tenant);
        landlord.createContribution("NEPA Bill", 5000, LocalDate.now());

        tenant.makePayment(5000);

        assertEquals(1, tenant.getPaymentHistory().size());
        assertEquals(5000.0, tenant.getPaymentHistory().get(0).getAmount());
    }

    @Test
    public void testThatLandlordCanViewTotalPayments() {
        landlord.addTenant(tenant);
        landlord.createContribution("NEPA Bill", 5000, LocalDate.now());

        tenant.makePayment(3000);

        assertEquals(3000.0, landlord.getTotalPayments());
    }
}
