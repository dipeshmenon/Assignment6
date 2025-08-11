package com.hdfc.policy.models;
import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;

import java.util.*;

public class Customer {
    private final String customerId;
    private String name;
    private int age;
    private Map<String, Policy> policies;

    public Customer(String customerId, String name, int age) {
        this.customerId = customerId;
        this.name = name;
        this.age = age;
        this.policies = new HashMap<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public Map<String, Policy> getPolicies() {
        return policies;
    }

    public String getName() {
        return name;
    }

    public void addPolicy(Policy policy) {
        policies.put(policy.getPolicyId(), policy);
    }

    public void removePolicy(String policyId) throws CustomerNotFoundException {
        if (!policies.containsKey(policyId)) {
            throw new PolicyNotFoundException("Policy ID not found: " + policyId);
        }
        policies.remove(policyId);
    }

    @Override
    public boolean equals(Object o) {
        return (o instanceof Customer) && this.customerId.equals(((Customer) o).customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%s, name=%s, age=%d]", customerId, name, age);
    }
}
