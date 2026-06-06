package org.example.productservice.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @GetMapping
    public String hello() {
        return "Product Service";
    }
}
