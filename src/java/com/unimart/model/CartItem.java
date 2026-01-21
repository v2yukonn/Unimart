package com.unimart.model;

import java.io.Serializable;

public class CartItem extends Item implements Serializable {
    
    private int cartId;

    public CartItem() {
        super(); 
    }

    // Getters and Setters
    public int getCartId() { 
        return cartId; 
    }
    public void setCartId(int cartId) { 
        this.cartId = cartId; 
    }
}