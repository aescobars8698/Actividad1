/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopropuestono17;

/**
 *
 * @author Usuario
 */
public class Calculos {
    static double calcular_area(double r) {
        double area = Math.pow(r, 2)*Math.PI;
        return area;
    }
    
    static double calcular_circunferencia(double r) {
        double circunferencia = 2 * Math.PI * r;
        return circunferencia;
    }
}

