package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yessm
 */
public class Amount {    
    private double value;
    private String currency;

    
    
    //constructor
   //Como euro es un valor que no se cambia, no hace falta ponerlo en() ya que sera un valor fijo 
    public Amount(double value) {
        this.value = value;
        this.currency = "euro";
    }
    
    public String getCurrency() {
        return currency;
    }
     public double getValue() {
        return value;
    }
    
    public void setValue(double value) {
        this.value = value;
    }
    
    
    
     //crear el toString para que muestre el value y el currency
    @Override
    public String toString (){
        return  " " + value + " " + currency ;
    }


    
    
}
