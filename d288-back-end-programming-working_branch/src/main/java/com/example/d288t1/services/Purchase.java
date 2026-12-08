package com.example.d288t1.services;


import com.example.d288t1.entities.Cart;
import com.example.d288t1.entities.CartItem;
import com.example.d288t1.entities.Customer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Purchase {

    private Customer customer;

    private Set<CartItem> cartItems = new HashSet<>();

    private Cart cart;


}
