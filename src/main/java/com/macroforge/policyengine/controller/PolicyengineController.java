package com.macroforge.policyengine.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.policyengine.client.CoreapiClient;
@RestController
@RequestMapping("/policyengine")
public class PolicyengineController {
    private final CoreapiClient coreapiClient;
    public PolicyengineController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getPolicyengine(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "policy-engine data for ID: " + id;
    }
}
