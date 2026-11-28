/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author tumelo
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        System.out.println("Hello welcome to the System");
        Person p = new Person("Tumelo",30, 3000.00);
        System.out.println("User name: " + p.GetName());
        System.out.println("User age: " + p.GetAge());
        System.out.println(p.toString());
    }
}
