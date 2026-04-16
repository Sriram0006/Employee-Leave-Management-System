package com.elms;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class LeaveService {
    private Map<String, Integer> leaveBalances = new HashMap<>();

    public LeaveService() {
        // Initialize with a sample employee
        leaveBalances.put("EMP001", 20);
    }

    public String processLeave(String empId, int requestedDays) {
        int currentBalance = leaveBalances.getOrDefault(empId, 0);

        if (requestedDays <= 0) return "REJECTED: Invalid Days";
        
        if (currentBalance >= requestedDays) {
            leaveBalances.put(empId, currentBalance - requestedDays);
            return "APPROVED";
        }
        return "REJECTED: Insufficient Balance";
    }

    public int getBalance(String empId) {
        return leaveBalances.getOrDefault(empId, 0);
    }
}