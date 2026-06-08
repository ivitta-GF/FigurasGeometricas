/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circulos;
import figurasgeometricas.figuras;

public class Circulo extends figuras  {
    
    
    private double diametro;
    private double radio;
    private static final double PI= Math.PI;
    @Override
    public double calcularPerimetro() {
        this.perimetro = 2 * Circulo.PI * this.radio;
        
       return perimetro;
    }

    @Override
    public double calcularArea() {
        this.area = Math.pow(radio, 2)* Circulo.PI;
        return area; 
    }
    public double calcularDiametro(){
     this.diametro= radio * 2;
        
        return diametro;
    }
        

    public double getDiametro() {
        return diametro;
    }

    public double getRadio() {
        return radio;
    }

    public static double getPI() {
        return PI;
    }
 
    public void setRadio(){
        this.radio = radio;
    }

    public Circulo(double radio) {
        this.radio = radio;
    }
    
       
    
    
    
    
}
