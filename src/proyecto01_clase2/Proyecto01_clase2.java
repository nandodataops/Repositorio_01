/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto01_clase2;

/**
 *
 * @author Fernando
 */
import java.util.Scanner;
public class Proyecto01_clase2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n1, n2, n3, suma;
        Scanner lectura = new Scanner(System.in);
        System.out.println("ingresar numero 1:");
        n1=lectura.nextInt();
        System.out.println("ingresar numero 2:");
        n2=lectura.nextInt();
        System.out.println("ingresar numero 2:");
        n3=lectura.nextInt();
        suma=n1+n2+n3;
        System.out.println("La suma es: "+suma);
    }
    
}
