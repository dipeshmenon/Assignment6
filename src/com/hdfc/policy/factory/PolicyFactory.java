package com.hdfc.policy.factory;
import com.hdfc.policy.models.HealthInsurancePolicy;
import com.hdfc.policy.models.LifeInsurancePolicy;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.models.TermInsurancePolicy;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class PolicyFactory {
    private static final Map<String, Function<PolicyInput, Policy>> creators = new HashMap<>();

    static {
        creators.put("LIFE", input -> new LifeInsurancePolicy(input.policyId, input.premium, input.termYears));
        creators.put("HEALTH", input -> new HealthInsurancePolicy(input.policyId, input.premium, input.termYears));
        creators.put("TERM", input -> new TermInsurancePolicy(input.policyId, input.premium, input.termYears));
    }

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        Function<PolicyInput, Policy> creator = creators.get(type.toUpperCase());
        if (creator == null) throw new IllegalArgumentException("Invalid policy type: " + type);
        return creator.apply(new PolicyInput(policyId, premium, termYears));
    }

    private static class PolicyInput {
        String policyId;
        double premium;
        int termYears;

        PolicyInput(String policyId, double premium, int termYears) {
            this.policyId = policyId;
            this.premium = premium;
            this.termYears = termYears;
        }
    }
}
