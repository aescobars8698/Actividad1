/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopropuestono12;

/**
 *
 * @author Usuario
 */
public class Calculos {
    
    static double calcular_salario_bruto(double pesos_hora, double horas) {
    double salario_bruto = pesos_hora * horas;
    return salario_bruto; // Devuelve el valor de la variable 'edalber'
    }
    
    static double calcular_retencion(double salario_bruto) {
    double retencion = 0.125 * salario_bruto;
    return retencion; // Devuelve el valor de la variable 'edjuan'
    }
    
    static double calcular_salario_neto(double salario_bruto) {
    double salario_neto = salario_bruto * 0.875;
    return salario_neto; // Devuelve el valor de la variable 'edmama'
    }
}
