/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookstore.User;

/**
 *
 * @author ametw
 */
public class UserInfo {
    private String userName;
    private String email;

    public UserInfo(String userName, String email) {
        this.userName = userName;
        this.email = email;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }
    

    @Override
    public String toString() {
        return "UserInfo{" + "userName=" + userName + ", email=" + email + '}';
    }
}
