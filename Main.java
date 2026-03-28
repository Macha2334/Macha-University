package com.app;
import javax.swing.JOptionPane;
class Main{
    public static void main(String args[]){
        String name = JOptionPane.showInputDialog(
            "Enter your name:"
        );
        String msg = "Hello, " + name + "! Welcome to Java.";
        JOptionPane.showMessageDialog(null, msg);
    }
}