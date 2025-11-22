package hbs.controller;

import hbs.model.Customer;
import hbs.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {

    private final CustomerRepository customerRepository;

    public AuthController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Home page (login + sign up)
    @GetMapping("/")
    public String home() {
        return "home";   // -> templates/home.html
    }

    // ✅ Parent page mapping
    @GetMapping("/parentPage")
    public String parentPage() {
        return "parentPage";   // -> templates/parentPage.html
    }

    // Login handler
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        Optional<Customer> customer =
                customerRepository.findByUsernameAndPassword(username, password);

        if (customer.isPresent()) {
            // ✅ This goes to /parentPage (NOT /parentPage.html)
            return "redirect:/parentPage";
        } else {
            // back to home with error param
            return "redirect:/?error=invalid";
        }
    }
}
