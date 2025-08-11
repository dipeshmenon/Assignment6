package com.hdfc.policy.models;

import java.util.Objects;

public abstract class Policy implements PolicyOperations {
    private final String policyId;
    protected double premiumAmount;
    protected int termYears;

    public Policy(String policyId, double premiumAmount, int termYears) {
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    public String getPolicyId() {
        return policyId;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public int getTermYears() {
        return termYears;
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Policy)) return false;
        Policy that = (Policy) o;
        return policyId.equals(that.policyId);
    }

    @Override
    public String toString() {
        return String.format("%s [ID=%s, Premium=%.2f, Term=%d]",
                this.getClass().getSimpleName(), policyId, premiumAmount, termYears);
    }
}
