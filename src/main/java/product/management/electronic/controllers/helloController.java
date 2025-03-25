package product.management.electronic.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/hello")
public class helloController {
    @GetMapping("")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getHello() {
        return "hello";
    }
}
