/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.Books;

/**
 *
 * @author ametw
 */
import java.util.*;
public class Book {
    private String bookTitle;
    private String bookAuthor;
    private String bookISBN;
    private double price;

    public Book(String bookTitle, String bookAuthor, String bookISBN, double price) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookISBN = bookISBN;
        this.price = price;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public String getBookISBN() {
        return bookISBN;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Book{" + "bookTitle=" + bookTitle + ", bookAuthor=" + bookAuthor + ", bookISBN=" + bookISBN + ", price=" + price + '}';
    }
}
