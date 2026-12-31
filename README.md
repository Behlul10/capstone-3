# Video Game Store Application

## Description
A video-game store e-commerce website with a REST API built with Java and Spring Boot, using MySQL database. 

Users can: 
- browse and search for games
- register and log-in
- add games to a cart
- update their profile
- check out

**Tools used:** Java, Spring Boot, Spring Data JPA, Spring Security with login tokens, MySQL, Maven, and Insomnia for API testing

## Screenshots

## Interesting code
[`OrderService`](src/main/java/org/yearup/service/OrdersService.java) - `createOrder` method
```java
    @Transactional // The cart items move as a whole if one fails all fail
    public Order createOrder(int userId){
        Profile profile = profileRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
        ShoppingCart cart = shoppingCartService.getUserCartById(userId);
        if (cart.getItems().isEmpty()) {
            //instead of a return statement it's an HTTP status code exception carrying the status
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
```
*Why it's interesting*: 
- The method turns a temporary cart into a permanent order
- Failure mode: The `@Transactional` annotation means that if one of at least one process fails like saving the order, saving the line items, or clearing the cart fails, everything rolls back. None of the orders are half complete and there are no lost carts.
- Accurate History: It copies the price and shipping address at the time of order so if something changes over time we do not rely on the current data that could be different. 

## First-time setup (Windows Command Prompt)

**You'll need:** Git, JDK 17, and MySQL 8 running on port 3306, with `mysql` on your PATH.

1. Download the project:
   ```bat
   git clone https://github.com/Behlul10/capstone-3.git
   cd capstone-3
   ```
2. Create the database. Enter your MySQL password when asked. Running this again resets all the data.
   ```bat
   mysql -u root -p -e "source database/create_database_videogamestore.sql"
   ```

## Running the app

1. From the `capstone-3` folder, set your JDK 17 folder and MySQL password:
   ```bat
   set JAVA_HOME=C:\path\to\your\jdk-17
   set DB_PASSWORD=your_password
   ```
2. In the same window, start the API:
   ```bat
   .\mvnw.cmd spring-boot:run
   ```
3. Open http://localhost:8080/products to check that it works. Press `Ctrl + C` to stop it.

**Test login:** username `user`, password `password`