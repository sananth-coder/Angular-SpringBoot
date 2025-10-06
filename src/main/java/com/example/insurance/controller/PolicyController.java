package com.example.insurance.controller;

import com.example.insurance.model.Policy;
import com.example.insurance.model.User;
import com.example.insurance.repository.PolicyRepository;
import com.example.insurance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin("*") // allow Angular frontend
public class PolicyController {

    @Autowired
    private PolicyRepository policyRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @PostMapping
    public Policy createPolicy(@RequestBody Policy policy) {
        return policyRepository.save(policy);
    }
    @PostMapping("/buy/{userId}")
    public String buyPolicy(@PathVariable Long userId, @RequestBody Policy policy){
        Optional<User> useropt = userRepository.findById(userId);
        if(useropt.isEmpty()){
            return "user not found!";
        }
        policy.setUser(useropt.get());
        policyRepository.save(policy);
        return "policy Purchased Successfully!";
    }
    @GetMapping("/user/{userId}")
    public List<Policy> getUserPolicies(@PathVariable Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return new ArrayList<>(); // or throw exception
        }
        return userOpt.get().getPolicies();
    }
    @PutMapping("/upgrade/{policyId}")
    public String upgradePolicy(@PathVariable Long policyId, @RequestBody Policy updatedPolicy) {
        Optional<Policy> policyOpt = policyRepository.findById(policyId);
        if (policyOpt.isEmpty()) return "Policy not found!";

        Policy policy = policyOpt.get();
        policy.setPremium(updatedPolicy.getPremium());
        policy.setBenefits(updatedPolicy.getBenefits());
        policyRepository.save(policy);

        return "Policy upgraded successfully!";
    }
    @DeleteMapping("/delete/{policyId}")
    public String deletePolicy(@PathVariable Long policyId) {
        Optional<Policy> policyOpt = policyRepository.findById(policyId);
        if (policyOpt.isEmpty()) return "Policy not found!";

        policyRepository.delete(policyOpt.get());
        return "Policy deleted successfully!";
    }



}
