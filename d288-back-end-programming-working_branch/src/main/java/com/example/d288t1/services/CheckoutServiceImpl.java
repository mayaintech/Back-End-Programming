package com.example.d288t1.services;

import com.example.d288t1.dao.CartItemRepository;
import com.example.d288t1.dao.CartRepository;
import com.example.d288t1.dao.CustomerRepository;
import com.example.d288t1.entities.Cart;
import com.example.d288t1.entities.CartItem;
import com.example.d288t1.entities.Customer;
import com.example.d288t1.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {


    private CartRepository cartRepository;
    private CustomerRepository customerRepository;


    public CheckoutServiceImpl(CustomerRepository customerRepository , CartRepository cartRepository) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        //retrieve the cart info from services
        Cart cart = purchase.getCart();
        cart.setStatus(StatusType.ordered);

        //generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        //populate cart with cartItem
        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item -> {
            cart.add(item);
            item.setCart(cart);
        });

        //add cart to customer
        Customer customer = purchase.getCustomer();
        cart.setCustomer(customer);
        customer.add(cart);

        //save to DB
        cartRepository.save(cart);


        //return response
        return new PurchaseResponse(orderTrackingNumber);

    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }


}
