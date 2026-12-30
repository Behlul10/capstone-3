package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

// convert this class to a REST controller

@RestController
@CrossOrigin
@PreAuthorize("isAuthenticated()")
@RequestMapping("cart")
public class ShoppingCartController
{
    private ShoppingCartService shoppingCartService;
    private UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }


    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        return shoppingCartService.getUserCartById(userId);
    }

    @PostMapping("/products/{id}")
    public ResponseEntity<ShoppingCart> addToCart(@PathVariable int id, Principal principal) {
        User user = userService.getByUserName(principal.getName());
        ShoppingCart updated = shoppingCartService.addItemToCart(user.getId(), id);
        return ResponseEntity.status(HttpStatus.CREATED).body(updated);
    }


    @PutMapping("/products/{id}")
    public ResponseEntity<ShoppingCart> updateShoppingCart(@PathVariable int id, @RequestBody ShoppingCartItem item, Principal principal) {
        User user = userService.getByUserName(principal.getName());
        ShoppingCart updated = shoppingCartService.updateCart(user.getId(), id, item.getQuantity());
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping
    public ResponseEntity<ShoppingCart> deleteAllItems(Principal principal){
        User user = userService.getByUserName(principal.getName());
        shoppingCartService.deleteCart(user.getId());
        ShoppingCart cart = shoppingCartService.getUserCartById(user.getId());
        return  ResponseEntity.ok(cart);
    }
}

