package com.bcarpio.shared.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SumController {
    @Autowired
    private SumAudit audit;

    public static class SumRequest {
        public int a;
        public int b;
    }

    @PostMapping("/sum")
    public int sum(@RequestBody SumRequest req) {
        audit.record(req.a, req.b);
        return req.a + req.b;
    }
}
