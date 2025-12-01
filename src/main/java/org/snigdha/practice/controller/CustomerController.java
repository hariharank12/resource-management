package org.snigdha.practice.controller;

import org.snigdha.practice.dto.CustomerDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/customer")
public class CustomerController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }

    @PostMapping("/create")
    public ResponseEntity<String> create(@Valid @RequestBody CustomerDto dto) {
        return ResponseEntity.ok("Valid input: " + dto.getFruitName() + ", " + dto.getVegetableName());
    }
}