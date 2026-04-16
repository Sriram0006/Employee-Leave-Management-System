package com.elms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LeaveServiceTest {

    private final LeaveService leaveService = new LeaveService();

    @Test
    void testSuccessfulApproval() {
        String result = leaveService.processLeave("EMP001", 5);
        assertEquals("APPROVED", result);
        assertEquals(15, leaveService.getBalance("EMP001"));
    }

    @Test
    void testInsufficientBalance() {
        String result = leaveService.processLeave("EMP001", 25);
        assertEquals("REJECTED: Insufficient Balance", result);
    }
}