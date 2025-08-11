package com.hdfc.policy.models;

public class LifeInsurancePolicy extends Policy {

    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        // Life insurance with compound growth at 8% annually
        return getPremiumAmount() * getTermYears() * Math.pow(1.08, getTermYears());
    }

    @Override
    public String toString() {
        return "Life Insurance - " + super.toString();
    }
}
