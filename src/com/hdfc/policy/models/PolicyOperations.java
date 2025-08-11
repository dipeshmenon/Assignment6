package com.hdfc.policy.models;

public interface PolicyOperations {
    double calculateMaturityAmount();


    static void printPolicyType() {
        System.out.println("General Policy Type");
    }
}

