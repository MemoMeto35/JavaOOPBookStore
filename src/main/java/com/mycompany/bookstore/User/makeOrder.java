/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.User;

/**
 *
 * @author ametw
 */
import com.mycompany.bookstore.User.UserInfo;
import com.mycompany.bookstore.Cart.CartItems;
import java.util.List;
import java.util.ArrayList;
public class makeOrder {
    private UserInfo user;
    private List<CartItems> cart;
    private double totalPrice;
    private String orderStatus;

    public makeOrder(UserInfo user, List<CartItems> cart) {
        this.user = user;
        this.cart = cart;
        this.totalPrice = myTotal();
    }
    private double myTotal(){
        double ans = 0;
        for(CartItems i:cart){
            ans+=i.totalPrice();
        }
        return ans;
    }
    public double getTot(){
        return this.totalPrice;
    }
}
