/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package figurasgeometricas;

import circulos.Circulo;


public class FigurasGeometricas {

    
    public static void main(String[] args) {
        
       Circulo c1= new Circulo(2);
       c1.calcularArea();
       c1.calcularDiametro();
       c1.calcularPerimetro();
               
        System.out.println(c1.getRadio());
        
        
    }
    
}
