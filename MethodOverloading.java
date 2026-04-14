/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metthod;

/**
 *
 * @author SASKI
 */
public class MethodOverloading {

    double hitungDiskon(double total) {
        return total * 0.9;
    }

    double hitungDiskon(double total, boolean member) {
        if(member){
            return total * 0.8;
        }
        return total * 0.9;
    }

    public static void main(String[] args) {
        MethodOverloading d = new MethodOverloading();

        System.out.println("Overloading Method");
        System.out.println("Tanpa member: " + d.hitungDiskon(100000));
        System.out.println("Dengan member: " + d.hitungDiskon(100000, true));
    }
}
    

