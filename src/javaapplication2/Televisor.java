/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author UPN
 */
public class Televisor{
   
    private String marca;
    private String pulgadas;
    private int codigo;

    public Televisor(String marca, String pulgadas, int codigo) {
        this.marca = marca;
        this.pulgadas = pulgadas;
        this.codigo = codigo;

    } 
    
    void televisor(){
          
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(String pulgadas) {
        this.pulgadas = pulgadas;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    @Override
    public String toString() {
        return "Marca: " + marca + " | Pulgadas: " + pulgadas + " | Código: " + codigo;
    }
    
}




