/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Owner
 */
public class Main {
    public static void main(String[] args) {
        //Aqui creamos un objeto de la clase AutoMovil
        AutoMovil auto = new AutoMovil();
        auto.setMarca("Toyota");
        auto.setModelo("Corolla");
        auto.setAño(2022);
        auto.encender();
        auto.acelerar();
        auto.frenar();
        auto.apagar();
        
        System.out.println("\n                           ");
        
        //Aqui creamos un objeto de la clase HondaCivic
        HondaCivic civic = new HondaCivic();
        civic.setMarca("Honda");
        civic.setModelo("Civic Sport");
        civic.setAño(2023);
        civic.encender();
        civic.acelerar();
        civic.frenar();
        civic.apagar();
        
    }
    
}
