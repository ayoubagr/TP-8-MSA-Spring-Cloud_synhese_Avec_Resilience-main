package ma.formations.customerservice.web;

import lombok.RequiredArgsConstructor;
import ma.formations.customerservice.entities.Customer;
import ma.formations.customerservice.repositories.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerRestController {

    private final CustomerRepository customerRepository;

    @GetMapping("/customers")
    public List<Customer> customers() {
        return customerRepository.findAll();
    }

    @GetMapping("/customers/{id}")
    public Customer customer(@PathVariable Long id) {
        return customerRepository.findById(id).orElseThrow();
    }
}
