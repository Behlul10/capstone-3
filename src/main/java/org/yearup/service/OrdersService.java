package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.ProfileRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrdersService {

    private OrderRepository orderRepository;
    private OrderLineItemRepository orderLineItemRepository;
    private ShoppingCartService shoppingCartService;
    private ProfileRepository profileRepository;

    public OrdersService(OrderRepository orderRepository, OrderLineItemRepository orderLineItemRepository, ShoppingCartService shoppingCartService, ProfileRepository profileRepository) {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileRepository = profileRepository;
    }


    @Transactional
    public Order createOrder(int userId){
        Profile profile = profileRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
        ShoppingCart cart = shoppingCartService.getUserCartById(userId);
        if (cart.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
        }
        Order order = new Order(0, userId, LocalDateTime.now(), profile.getAddress(), profile.getCity(), profile.getState(), profile.getZip(), BigDecimal.ZERO);
        Order savedOrder = orderRepository.save(order);
        for (ShoppingCartItem item : cart.getItems().values()) {
            OrderLineItem lineItem = new OrderLineItem(
                    0,
                    savedOrder.getOrderId(),
                    item.getProductId(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getDiscountPercent()
            );
            orderLineItemRepository.save(lineItem);
        }
        shoppingCartService.deleteCart(userId);
        return savedOrder;
    }
}
