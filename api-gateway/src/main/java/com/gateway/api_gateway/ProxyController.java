package com.gateway.api_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ProxyController {
    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/proxy/user/1")
    public String getUser() {

        String upstreamUrl = "http://localhost:8080/user/1";
        String response = restTemplate.getForObject(upstreamUrl, String.class);

        // return "GATEWAY WORKING :) ";
        return response;
    }
}
