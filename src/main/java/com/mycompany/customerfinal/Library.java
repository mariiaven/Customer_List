/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerfinal;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author mariavengerska
 */
public class Library {
    
    ArrayList<Customer> cuslist = new ArrayList<> ();
private final String file = "customers.dat";
Library (){
}

public String display(){
String s ="";
for (int i=0; i<cuslist.size(); i++){
s=s+cuslist.get(i).display ();
}
return s;
}
public void addCustomer (String t, String a, String i, String o, String p){
cuslist.add (new Customer(t,a, i,o,p));
saveToFile();
}

public void removeCustomer(int i){
cuslist.remove(i);
saveToFile ();
}
public void saveToFile() {
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
oos.writeObject(cuslist);
} catch (IOException e) {
System.out.println("Error saving data: " + e.getMessage ()) ;
JOptionPane.showMessageDialog(null, "Error saving data: " + e.getMessage ());
}
}

public void loadFromFile() {
try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
cuslist = (ArrayList<Customer>) ois.readObject();
} catch (IOException | ClassNotFoundException e) {
System.out.println("No saved data found. Starting fresh.");
JOptionPane.showMessageDialog(null, "No saved data found. Starting fresh.");
}
}
}
