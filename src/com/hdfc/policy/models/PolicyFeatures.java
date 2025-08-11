package com.hdfc.policy.models;

public interface PolicyFeatures {
    default void printWelcomeMessage() {
        System.out.println("Welcome to HDFC Life com.hdfc.policy.models.Policy Management!");
    }

    static void companyInfo() {
        System.out.println("HDFC Life: Your trusted insurance partner.");
    }
}
