package com.hdfc.policy.models;

public class TermInsurancePolicy extends Policy {

    public TermInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        // Term insurance typically has no maturity benefit (pure protection)
        // Returns nominal amount (10% of total premiums paid)
        return getPremiumAmount() * getTermYears() * 0.1;
    }

    @Override
    public String toString() {
        return "Term Insurance - " + super.toString();
    }
}
