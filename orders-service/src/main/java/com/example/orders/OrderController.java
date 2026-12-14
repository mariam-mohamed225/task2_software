package com.example.orders;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

@RestController
public class OrderController {
    private final Queue<String> orders = new ConcurrentLinkedQueue<>();
    private final MenuClient menuClient;

    public OrderController(MenuClient menuClient) {
        this.menuClient = menuClient;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        Optional<Double> price = menuClient.findPrice(item);
        if (price.isEmpty()) return "Error: not on the menu";
        orders.add(customer + ":" + item);
        return "Order for " + item + " costs " + price.get() + " EGP";
    }
}
