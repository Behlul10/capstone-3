package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.beans.Transient;
import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    /**
     * returns the cart provided by the userId
     */
    public ShoppingCart getUserCartById(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        List<CartItem> usercart = shoppingCartRepository.findByUserId(userId);
        ShoppingCart cart = new ShoppingCart();
        for (int i = 0; i < usercart.size(); i++) {
            CartItem row = usercart.get(i);
            Product p = productService.getById(row.getProductId());
            if (p != null){
                ShoppingCartItem cartItem = new ShoppingCartItem();
                cartItem.setProduct(p);
                cartItem.setQuantity(row.getQuantity());
                cart.add(cartItem);
            }
        }
        return cart;
    }

    /**
     *  Enter the users id and the item you want to add
     */
    public ShoppingCart addItemToCart(int userId, int productId) {
        ShoppingCart userCart = getUserCartById(userId);
        CartItem existingItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + 1);
            shoppingCartRepository.save(existingItem);
        } else {
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(1);
            shoppingCartRepository.save(newItem);
        }
        return getUserCartById(userId);
    }


    /**
     *
     * @param userId
     * @param productId
     * @param quantity
     * @returns updated cart
     */
    public ShoppingCart updateCart(int userId, int productId, int quantity) {
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (item != null) {
            if (quantity <= 0){
                shoppingCartRepository.delete(item);
            } else{
                item.setQuantity(quantity);
                shoppingCartRepository.save(item);
            }
        }
        return  getUserCartById(userId);
    }

    @Transactional
    public void deleteCart(int userId) {
        shoppingCartRepository.deleteByUserId(userId);
    }

}
