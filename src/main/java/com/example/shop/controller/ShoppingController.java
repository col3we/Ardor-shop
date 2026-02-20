package com.example.shop.controller;


import com.example.shop.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store/order")
public class ShoppingController {

    private final ShoppingCartService shoppingCartService;

    @Autowired
    public ShoppingController(final ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping(path = "/add")
    public String addItems(@RequestParam(value="item") List<Integer> items) {
        this.shoppingCartService.addItems(items);
        return "Successful added products";
    }

    @GetMapping(path = "/get")
    public List<Integer> getItems() {
        return shoppingCartService.getItems();
    }
}