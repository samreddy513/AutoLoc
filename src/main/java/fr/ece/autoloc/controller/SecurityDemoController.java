
package fr.ece.autoloc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityDemoController {

    @GetMapping("/api/public/ping")
    public String publicPing() {
        return "Public endpoint: AutoLoc API is working!";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello! You are authenticated.";
    }

    @GetMapping("/api/admin/report")
    public String adminReport() {
        return "Admin report: Access granted!";
    }
}
