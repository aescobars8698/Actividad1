/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioresuelto4;

/**
 *
 * @author Usuario
 */
public class Calculos {
    
    static double calcular_redalber(double edjuan) {
    double edalber = 2* (edjuan/3);
    return edalber; // Devuelve el valor de la variable 'edalber'
    }
    
    static double calcular_edana(double edjuan) {
    double edana = 4* (edjuan/3);
    return edana; // Devuelve el valor de la variable 'edjuan'
    }
    
    static double calcular_edmama(double edjuan, double edalber, double edana) {
    double edmama = edjuan + edalber + edana;
    return edmama; // Devuelve el valor de la variable 'edmama'
    }
}