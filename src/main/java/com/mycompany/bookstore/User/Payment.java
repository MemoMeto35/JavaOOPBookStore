/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.User;

import com.mycompany.bookstore.User.UserInfo;

/**
 *
 * @author ametw
 */
public class Payment {
    public boolean Pay(UserInfo user, double amount){
        System.out.println("Payment is going through of $"+amount+ " for " + user.getUserName() );
        return true;
    }
}
