/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuestono12;

/**
 *
 * @author Usuario
 */
public class EjercicioPropuestoNo12 {

    public static void main(String[] args) {
    double pesos_hora = 5000;
    double horas = 48;
    
    double salario_bruto = Calculos.calcular_salario_bruto(pesos_hora, horas);
    
    double retencion = Calculos.calcular_retencion(salario_bruto);
    
    double salario_neto = Calculos.calcular_salario_neto(salario_bruto);
    
    System.out.println(" Salario bruto: " + salario_bruto);
    System.out.println(" Retencion: " + retencion);
    System.out.println(" salario neto " + salario_neto);
    }
}
