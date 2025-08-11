package com.hdfc.policy.models;

import java.util.Objects;

public abstract class Policy {
    private String policyId;
    private double premiumAmount;
    private int termYears;

    public Policy(String policyId, double premiumAmount, int termYears) {
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    // Abstract method to be implemented by concrete classes
    public abstract double calculateMaturityAmount();

    // Getters and Setters
    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public int getTermYears() {
        return termYears;
    }

    public void setTermYears(int termYears) {
        this.termYears = termYears;
    }

    @Override
    public String toString() {
        return "com.hdfc.policy.models.Policy ID: " + policyId + ", Premium: $" + premiumAmount +
                ", Term: " + termYears + " years, Maturity: $" + calculateMaturityAmount();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Policy policy = (Policy) o;
        return Double.compare(premiumAmount, policy.premiumAmount) == 0 && termYears == policy.termYears && Objects.equals(policyId, policy.policyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyId, premiumAmount, termYears);
    }
}
