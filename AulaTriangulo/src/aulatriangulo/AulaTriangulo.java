/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aulatriangulo;
import java.util.Scanner;
/**
 *
 * @author glbra
 */
public class AulaTriangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int x; 
        Triangulo t1 = new Triangulo();
        Triangulo t2 = new Triangulo(2.0, 3.5, 5.6, 0.0);
        
        t1.setC1(2);
        
        t2.setC1(4);
        
        System.out.print("Digite o primeiro cateto: ");
        double c1 = entrada.nextDouble();
        
        System.out.print("Digite o segundo cateto: ");
        double c2 = entrada.nextDouble();
        
        Triangulo t = new Triangulo();
        t.setC1(c1);
        t.setC2(c2);
        
        double area = t.calculaArea();
        double hipotenusa = t.calculahipotenusa();
        
        System.out.println("Area: " + area);
        System.out.println("Hipotenusa: " + hipotenusa);
        
        
        entrada.close();
        
    }
}
