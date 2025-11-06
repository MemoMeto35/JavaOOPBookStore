package com.mycompany.bookstore;

/**
 *
 * @author ametw
 */
import com.mycompany.bookstore.Books.Book;
import com.mycompany.bookstore.Books.Book;
import com.mycompany.bookstore.Books.Book;
import com.mycompany.bookstore.Books.Shelf;
import com.mycompany.bookstore.Books.Shelf;
import com.mycompany.bookstore.User.Payment;
import com.mycompany.bookstore.Cart.ShoppingCart;
import com.mycompany.bookstore.User.UserInfo;
import com.mycompany.bookstore.User.makeOrder;
import java.util.List;
import java.util.ArrayList;
public class BookStore {

    public static void main(String[] args) {
        Shelf store = new Shelf();
        store.addBook(new Book("The Adventures of Augie March", "Richard Lacayo", "132413", 4246.0));
        store.addBook(new Book("American Pastoral", "Richard Lacayo", "32542", 1562.0));
        store.addBook(new Book("All the Kings Men", "Richard Lacayo", "31345", 1752.0));
        store.addBook(new Book("Animal Farm", "Lev Grossman", "687478", 2566.0));
        store.addBook(new Book("Are You There God? It is Me, Margaret", "Lev Grossman", "3846", 256.0));

        UserInfo user = new UserInfo("Alio", "alio@gmail.com");
        store.displayBooks();
        System.out.println("------------------------------------------------------------------------");
        ShoppingCart cart = new ShoppingCart();
        Book book1 = store.searchByTitle("Animal Farm");
        if(book1!=null) cart.addBook(book1, 4);
        else{
            System.out.println("The Needed Book doesn't exist");
        }
        
        makeOrder order = new makeOrder(user, cart.getCart());
        Payment payment = new Payment();
        if(payment.Pay(user, order.getTot())){
              System.out.println("Payment Has Went Successfully for " +user.getUserName() + " with email " + user.getEmail());
        }
        else System.out.println("Paymet Has Failed");
      
    }
}
