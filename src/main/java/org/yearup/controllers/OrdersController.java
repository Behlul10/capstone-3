package org.yearup.controllers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yearup.models.User;
import org.yearup.repository.ShoppingCartRepository;
import org.yearup.service.OrdersService;
import org.yearup.service.ShoppingCartService;
import org.yearup.models.Order;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@CrossOrigin
@PreAuthorize("isAuthenticated()")
@RequestMapping("orders")
public class OrdersController {

    private final UserService userService;
    private final ShoppingCartRepository shoppingCartRepository;
    private ShoppingCartService shoppingCartService;
    private OrdersService ordersService;

    public OrdersController(UserService userService, ShoppingCartService shoppingCartService, ShoppingCartRepository shoppingCartRepository, OrdersService ordersService) {
        this.userService = userService;
        this.shoppingCartService = shoppingCartService;
        this.shoppingCartRepository = shoppingCartRepository;
        this.ordersService = ordersService;

    }

    @PostMapping
    public ResponseEntity<Order> createOrder(Principal principal) {
        // The cart lives inside ShoppingCartService
        User user = userService.getByUserName(principal.getName());
        Order order = ordersService.createOrder(user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
}
