/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author tumelo
 */
public class Person {
    public String name;
    public int age;
    public double amount;
    
    public Person(String name, int age, double amount){
        this.name=name;
        this.age=age;
        this.amount=amount;
    }
    public String GetName(){
        return name;
    }
    public int GetAge(){
        return age;
    }
    public double GetAmount(){
        return amount;
    }
    @Override
    public String toString(){
       return "The user named "+ name +" is " + age + " years old. Has began with R" +amount;
    }
}
