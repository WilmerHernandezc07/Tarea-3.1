/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Owner
 */
public class AutoMovil {
    //Atributos privados
    private String marca;
    private String modelo;
    private int año;
    private double velocidad;
    
    //Constructor
    public AutoMovil() {
        System.out.println("Constructor de AutoMovil");
    }
    
    //Metodos
    public void encender() {
        System.out.println("El AutoMovil esta encendido");
    }
    
    public void apagar() {
        System.out.println("El AutoMovil esta apagado");
    }
    
    public void acelerar() {
        velocidad += 10;
        System.out.println("Acelerando a velocidad actual: " +velocidad+ "km/h");
    }
    
    public void frenar() {
        velocidad -=10;
        if (velocidad < 0) velocidad = 0;
        System.out.println("Frenando a velocidad actual: " +velocidad+ "km/h");
    }
    
    //Getters y Setters
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    public double getVelocidad() {
        return velocidad;
    }
    
    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
}
