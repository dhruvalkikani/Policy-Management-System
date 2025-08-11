package com.hdfc.policy.models;

public class HealthInsurancePolicy extends Policy {

    public HealthInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        // Health insurance with minimal growth (2% total)
        return getPremiumAmount() * getTermYears() * 1.02;
    }

    @Override
    public String toString() {
        return "Health Insurance - " + super.toString();
    }
}
