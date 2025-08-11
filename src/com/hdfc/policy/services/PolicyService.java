package com.hdfc.policy.services;

import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.repository.Repository;

import java.util.*;
import java.util.stream.Collectors;

public class PolicyService {
    private static volatile PolicyService instance;
    private Repository<Customer> customerRepo = new Repository<>();

    private PolicyService() {}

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

    public void addCustomer(Customer c) {
        customerRepo.add(c.getCustomerId(), c);
    }

    public void addPolicyToCustomer(String customerId, String type, String policyId, double premium, int termYears) {
        Customer c = customerRepo.get(customerId);
        if (c == null) throw new CustomerNotFoundException("com.hdfc.policy.models.Customer not found");
        Policy policy = PolicyFactory.createPolicy(type, policyId, premium, termYears);
        c.addPolicy(policy);
    }

    public void removeCustomer(String customerId) {
        customerRepo.remove(customerId);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer c = customerRepo.get(customerId);
        if (c == null) throw new CustomerNotFoundException("com.hdfc.policy.models.Customer not found");
        if (!c.getPolicies().containsKey(policyId)) throw new PolicyNotFoundException("com.hdfc.policy.models.Policy not found");
        c.removePolicy(policyId);
    }

    public double calculateTotalMaturity(String customerId) {
        Customer c = customerRepo.get(customerId);
        if (c == null) throw new CustomerNotFoundException("com.hdfc.policy.models.Customer not found");
        return c.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public void listCustomersSortedByName() {
        new TreeMap<>(customerRepo.listAll().stream()
                .collect(Collectors.toMap(Customer::getName, c -> c)))
                .values()
                .forEach(System.out::println);
    }

    public void listAllPoliciesSortedByPremium() {
        customerRepo.listAll().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(Comparator.comparingDouble(Policy::getPremiumAmount))
                .forEach(System.out::println);
    }

    public Map<String, List<String>> exportCustomerPolicyMap() {
        return customerRepo.listAll().stream()
                .collect(Collectors.toMap(Customer::getName,
                        c -> new ArrayList<>(c.getPolicies().keySet())));
    }

    // Iterators
    public void iteratePolicies(String customerId) {
        Customer c = customerRepo.get(customerId);
        if (c == null) throw new CustomerNotFoundException("com.hdfc.policy.models.Customer not found");

        // keySet
        System.out.println("Using keySet:");
        for (String pid : c.getPolicies().keySet()) {
            System.out.println(c.getPolicies().get(pid));
        }

        // entrySet
        System.out.println("Using entrySet:");
        for (Map.Entry<String, Policy> e : c.getPolicies().entrySet()) {
            System.out.println(e.getKey() + " => " + e.getValue());
        }

        // forEach Java 8
        System.out.println("Using forEach:");
        c.getPolicies().forEach((id, policy) -> System.out.println(id + " => " + policy));
    }
}
