package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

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

    public ShoppingCart getByUserId(int userId)
    {
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
        ShoppingCart shoppingcart = new ShoppingCart();
        for (CartItem item : cartItems) {
            Product product = productService.getById(item.getProductId());
            if(product == null){
                continue;
            }
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
            shoppingCartItem.setProduct(product);
            shoppingCartItem.setQuantity(item.getQuantity());
            shoppingcart.add(shoppingCartItem);
        }
        return shoppingcart;
    }

    public ShoppingCart addProduct(int userId, int productId){

        Product product = productService.getById(productId);

        if(product == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");

        }

        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if(cartItem == null){

            cartItem = new CartItem();

            cartItem.setUserId(userId);

            cartItem.setProductId(productId);

            cartItem.setQuantity(1);
        }

        else{

            cartItem.setQuantity(cartItem.getQuantity() + 1);

        }

        shoppingCartRepository.save(cartItem);

        return getByUserId(userId);
    }

    public ShoppingCart updateQuantity(int userId, int productId, int quantity)
    {
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (cartItem == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found in cart");
        }

        if (quantity < 0)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid quantity");
        }

        if (quantity == 0)
        {
            shoppingCartRepository.delete(cartItem);
        }
        else
        {
            cartItem.setQuantity(quantity);
            shoppingCartRepository.save(cartItem);
        }

        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
        return getByUserId(userId);
    }
}
