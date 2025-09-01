/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuestono17;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class EjercicioPropuestoNo17 {

    public static void main(String[] args) {
    double r, area, circunferencia;
    
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Ingrese el radio del circulo: ");
    r = scanner.nextDouble();
    
    area = Calculos.calcular_area(r);
    
    circunferencia = Calculos.calcular_circunferencia(r);
    
    
    System.out.println("El valor del area es: " + area);
    System.out.println("El valor de la circunferencia es: " + circunferencia);
    }
}