/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package formulatresvariable;

import java.util.Scanner;

/**
 *
 * @author pc
 */
public class FormulaTresVariable {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        System.out.print("Ingresa el valor de x: ");
        double x = lector.nextDouble();
        
        System.out.print("Ingresa el valor de y: ");
        double y = lector.nextDouble();
        
        System.out.print("Ingresa el valor de c: ");
        double c = lector.nextDouble();
         
        double z = (x + y) * c;
        
        System.out.println("El resultado de la formula (x + y) * c es: " + z);
        lector.close();
        
        // TODO code application logic here
    }
    
}
