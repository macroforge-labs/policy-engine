package com.macroforge.policyengine.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.policyengine.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class PolicyengineController {
    private final CoreapiClient coreapiClient;
    public PolicyengineController(String unusedParam, CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getPolicyengine(String unusedParam, @PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
