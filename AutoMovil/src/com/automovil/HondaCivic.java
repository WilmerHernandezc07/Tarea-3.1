/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Owner
 */
public class HondaCivic extends AutoMovil {
    //Constructor
    public HondaCivic() {
        System.out.println("Constructor de HondaCivic");
    }
    
    //Aqui estamos sobreescribiendo dos metodos de la clase padre
    @Override
    public void encender() {
        System.out.println("El Honda Civic esta encendido con el boton Start/Stop");
    }
    
    @Override
    public void acelerar() {
        double nuevaVelocidad = getVelocidad() +20;
        setVelocidad(nuevaVelocidad);
        System.out.println("El Honda Civic acelera rapido a velocidad actual: " +nuevaVelocidad+ "km/h");
    }
    
    
}
