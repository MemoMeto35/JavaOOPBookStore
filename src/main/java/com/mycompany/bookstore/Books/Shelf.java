/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.Books;

/**
 *
 * @author ametw
 */
import com.mycompany.bookstore.Books.Book;
import java.util.List;
import java.util.ArrayList;
public class Shelf {
    private List<Book> books = new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
    }
    public void displayBooks(){
        System.out.println("Available Books: ");
        for(Book b:books){
            System.out.println(b);
        }
    }
    public Book searchByTitle(String title){
        for(Book b:books){
            if(b.getBookTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

}
