package nimblix.in.HealthCareHub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class apiController {

    @GetMapping("/")
    public String api() {
        return "HealthCareHub API Running ✅";
    }
}