/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.Cart;

/**
 *
 * @author ametw
 */
import com.mycompany.bookstore.Cart.CartItems;
import com.mycompany.bookstore.Books.Book;
import java.util.ArrayList;
import java.util.List;
public class ShoppingCart {
    private  List<CartItems> cart = new ArrayList<>();
    public void addBook(Book book, int count){
        cart.add(new CartItems(book, count));
    }
    public List<CartItems> getCart(){
        return cart;
    }
    
    public double getTotal(){
        double ans = 0;
        for(CartItems l:cart){
            ans+=l.totalPrice();
        }
        return ans;
    }
}
