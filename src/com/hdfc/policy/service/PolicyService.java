package com.hdfc.policy.service;

import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.repository.Repository;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PolicyService {
    private static volatile PolicyService instance;
    private Repository<Customer> customerRepo;

    private PolicyService() {
        this.customerRepo = new Repository<>();
    }

    public static PolicyService getInstance() {
        if (instance == null) {
            synchronized (PolicyService.class) {
                if (instance == null) {
                    instance = new PolicyService();
                }
            }
        }
        return instance;
    }

    public void addCustomer(Customer customer) {
        customerRepo.add(customer.getCustomerId(), customer);
    }

    public void removeCustomer(String customerId) throws CustomerNotFoundException{
        if (!customerRepo.contains(customerId)) throw new CustomerNotFoundException("Customer not found");
        customerRepo.remove(customerId);
    }

    public void addPolicyToCustomer(String customerId, Policy policy) throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        customer.addPolicy(policy);
    }

    public void removePolicyFromCustomer(String customerId, String policyId)
            throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        customer.removePolicy(policyId);
    }

    public double calculateTotalMaturity(String customerId) throws CustomerNotFoundException {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found");
        return customer.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount).sum();
    }

    public void listAllCustomersSorted() {
        TreeMap<String, Customer> sorted = new TreeMap<>();
        for (Customer c : customerRepo.listAll()) {
            sorted.put(c.getName(), c);
        }
        sorted.values().forEach(System.out::println);
    }

    public void listAllPoliciesSortedByPremium() {
        List<Policy> allPolicies = new ArrayList<>();
        for (Customer c : customerRepo.listAll()) {
            allPolicies.addAll(c.getPolicies().values());
        }

        allPolicies.sort(Comparator.comparingDouble(Policy::getPremiumAmount));
        allPolicies.forEach(System.out::println);
    }

    public void exportCustomerPolicyMap() {
        Map<String, List<String>> exportMap = new HashMap<>();
        for (Customer c : customerRepo.listAll()) {
            List<String> policyIds = new ArrayList<>(c.getPolicies().keySet());
            exportMap.put(c.getName(), policyIds);
        }
        System.out.println(exportMap);
    }

    public void iteratePolicies() {
        for (Customer c : customerRepo.listAll()) {
            Map<String, Policy> map = c.getPolicies();


            for (String key : map.keySet()) {
                System.out.println("KeySet: " + key);
            }

        }}}
