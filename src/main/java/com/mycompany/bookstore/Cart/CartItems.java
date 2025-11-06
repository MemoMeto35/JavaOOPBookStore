/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.Cart;

import com.mycompany.bookstore.Books.Book;

/**
 *
 * @author ametw
 */
public class CartItems {
    private Book book;
    private int count;

    public CartItems(Book book, int count) {
        this.book = book;
        this.count = count;
    }
    public Book getBook() {
        return book;
    }

    public int getCount() {
        return count;
    }
    public double totalPrice(){
        return book.getPrice()*count;
    }
}
