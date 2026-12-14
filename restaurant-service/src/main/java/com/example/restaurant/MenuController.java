package com.example.restaurant;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class MenuController {
    private final Map<String, Double> menuPrices =
            new ConcurrentHashMap<>(Map.of("pizza", 120.0, "burger", 90.0));

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        Double price = menuPrices.get(item);
        if (price == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Not on the menu");
        }
        return price;
    }
}
