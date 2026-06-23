/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerfinal;

import java.io.Serializable;

/**
 *
 * @author mariavengerska
 */
public class Customer implements Serializable{
    String namesurname;
    String city;
    String phonenum;
    String email;
    String pic;
    
    
    Customer(String t, String a, String i, String o, String p){
        namesurname = t;
        city = a;
        phonenum = i;
        email = o;
        pic = p;
    }
    
    public String display(){
        String s = "";
        s=s+namesurname+"-"+city+"-"+phonenum+"-"+email+"-"+pic+"\n";
        return s;
    }
}
