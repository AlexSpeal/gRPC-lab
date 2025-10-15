package org.alexspeal.grpcclient.controller;

import org.alexspeal.grpcclient.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MathController {

    private final ClientService clientService;

    public MathController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/api/v1/fib")
    public List<Long> fib(@RequestParam(defaultValue = "10") Integer n) {
        return clientService.getFibonacci(n);
    }
}
