/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author DIEGO
 */
public class Principal {
    
    public static void main(String[] args){
        
       Televisor T1=new Televisor("Sony","65", 5023);
       
        System.out.println(T1.getMarca());
        System.out.println(T1.getPulgadas());
        System.out.println(T1.getCodigo());
    }

}
